package com.transit.ui;

import com.transit.model.BusLine;
import com.transit.model.CityMap;
import com.transit.model.Edge;
import com.transit.model.Node;
import com.transit.trip.ServiceArea;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Stroke;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.awt.image.BufferedImage;
import java.util.List;
import java.util.Map;

/**
 * Dessine la ville statique (routes, lignes de bus, arrêts, numéros de ligne) dans une image.
 * La carte ne change jamais : ce dessin n'est refait que si la fenêtre change de taille.
 */
final class MapRenderer {

    private static final Stroke ROAD_STROKE = new BasicStroke(5, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND);
    private static final Stroke LINE_STROKE = new BasicStroke(3, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND);
    private static final Font LINE_FONT = new Font("SansSerif", Font.BOLD, 14);
    private static final Color SERVICE_AREA_COLOR = new Color(0x2E, 0xCC, 0x71, 130);

    private final CityMap cityMap;
    private final Map<Integer, Color> lineColors;
    private final ServiceArea serviceArea;

    MapRenderer(CityMap cityMap, Map<Integer, Color> lineColors) {
        this(cityMap, lineColors, new ServiceArea(cityMap, ServiceArea.LIMIT_OF_HOPS));
    }

    MapRenderer(CityMap cityMap, Map<Integer, Color> lineColors, ServiceArea serviceArea) {
        this.cityMap = cityMap;
        this.lineColors = lineColors;
        this.serviceArea = serviceArea;
    }

    BufferedImage render(int width, int height, AffineTransform view) {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();
        g.setColor(Palette.BACKGROUND);
        g.fillRect(0, 0, width, height);
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.transform(view);
        drawRoads(g);
        drawLines(g);

        if (serviceArea != null) {
            for (int id : cityMap.intersectionIds()) {
                if (serviceArea.contains(id)) {
                    fillCircle(g, cityMap.node(id), 11, SERVICE_AREA_COLOR);
                }
            }
        }

        drawStops(g);
        drawLineNumbers(g);
        g.dispose();
        return image;
    }

    private void drawRoads(Graphics2D g) {
        g.setColor(Palette.ROAD);
        g.setStroke(ROAD_STROKE);
        for (Edge e : cityMap.edges()) {
            Node a = cityMap.node(e.a()), b = cityMap.node(e.b());
            g.draw(new Line2D.Double(a.x(), a.y(), b.x(), b.y()));
        }
    }

    private void drawLines(Graphics2D g) {
        g.setStroke(LINE_STROKE);
        for (BusLine line : cityMap.busLines()) {
            Path2D path = new Path2D.Double();
            Node first = cityMap.node(line.nodeIds().getFirst());
            path.moveTo(first.x(), first.y());
            for (int id : line.nodeIds()) {
                path.lineTo(cityMap.node(id).x(), cityMap.node(id).y());
            }
            g.setColor(lineColors.get(line.number()));
            g.draw(path);
        }
    }

    /** Anneau creux : arrêt de correspondance. Point blanc : arrêt. Point gris : simple intersection. */
    private void drawStops(Graphics2D g) {
        for (int id : cityMap.intersectionIds()) {
            Node n = cityMap.node(id);
            if (cityMap.isTransferStop(id)) {
                fillCircle(g, n, 9, Palette.STOP);
                fillCircle(g, n, 5, Palette.BACKGROUND);
            } else if (cityMap.isStop(id)) {
                fillCircle(g, n, 6, Palette.STOP);
            } else {
                fillCircle(g, n, 5, Palette.INTERSECTION);
            }
        }
    }

    private void drawLineNumbers(Graphics2D g) {
        g.setFont(LINE_FONT);
        for (BusLine line : cityMap.busLines()) {
            g.setColor(lineColors.get(line.number()));
            for (int terminal : List.of(line.nodeIds().getFirst(), line.nodeIds().getLast())) {
                Node n = cityMap.node(terminal);
                g.drawString(String.valueOf(line.number()), (float) n.x() + 10, (float) n.y() - 10);
            }
        }
    }

    private static void fillCircle(Graphics2D g, Node n, double radius, Color color) {
        g.setColor(color);
        g.fill(new Ellipse2D.Double(n.x() - radius, n.y() - radius, 2 * radius, 2 * radius));
    }
}