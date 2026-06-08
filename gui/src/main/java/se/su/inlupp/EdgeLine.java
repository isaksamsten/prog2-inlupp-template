package se.su.inlupp;

//PROG2 VT2026, Inlämningsuppgift, del 2
//Grupp 46
//Alexander Furu alde8816
//Anna Widman anwi7015
//Victor Damberg vida4417

import javafx.scene.paint.Color;
import javafx.scene.shape.Line;

//Visuel representation för en kant som kopplas mellan två stationer
public class EdgeLine extends Line {
    
    private final StationView fromStationView;
    private final StationView toStationView;

    private final int lineWidth = 8;

    public EdgeLine(StationView fromStationView, StationView toStationView, Color color) {
        this.fromStationView = fromStationView;
        this.toStationView = toStationView;

        this.setStroke(color);
        this.setStrokeWidth(lineWidth);

        this.startXProperty().bind(fromStationView.centerXProperty());
        this.startYProperty().bind(fromStationView.centerYProperty());
        this.endXProperty().bind(toStationView.centerXProperty());
        this.endYProperty().bind(toStationView.centerYProperty());

        this.toBack();

        this.setOnMouseClicked(e -> {
            if (this.getParent() instanceof Map map && map.getIsRemoving()) {
                map.chooseLineToRemove(this);

                e.consume();
            }
        });
    }

    public int getLineWidth() {
        return lineWidth;
    }

    public StationView getFromStationView() {
        return fromStationView;
    }

    public StationView getToStationView() {
        return toStationView;
    }
}
