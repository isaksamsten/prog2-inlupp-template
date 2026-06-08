package se.su.inlupp;

//PROG2 VT2026, Inlämningsuppgift, del 2
//Grupp 46
//Alexander Furu alde8816
//Anna Widman anwi7015
//Victor Damberg vida4417

import java.util.HashMap;
import java.util.Map;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

//Visuel representation av en station
public class StationView extends Group{
    private final Station station;
    private final Text label;

    //HashMap med olika färger som nyckel och en int som värde, tanken är att värdet säger hur många linjer av just den färgen som är kopplade till varje station
    //Så länge värdet är >= 1 så räknas det som att stationen är kopplad till den färgen
    private final Map<Color, Integer> numberOfLineColors = new HashMap<>();

    //Kan ändras till antingen en cirkel eller en rektangel
    private Shape visualShape;

    private final javafx.beans.property.DoubleProperty centerX = new javafx.beans.property.SimpleDoubleProperty();
    private final javafx.beans.property.DoubleProperty centerY = new javafx.beans.property.SimpleDoubleProperty();
    
    public StationView(Station station, double x, double y) {
        this.station = station;
        this.centerX.set(x);
        this.centerY.set(y);

        this.label = new Text(station.getName());
        this.label.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        this.getChildren().add(label);

        //Avgör vad som ska hända om en station blir klickad på
        this.setOnMouseClicked(e -> {
            if (this.getParent() instanceof se.su.inlupp.Map map && map.getIsConnecting()) {
                map.chooseConnectingStations(this);

                e.consume();
            }

            if (this.getParent() instanceof se.su.inlupp.Map map && map.getIsRemoving()) {
                map.chooseStationToRemove(this);

                e.consume();
            }

            if (this.getParent() instanceof se.su.inlupp.Map map && map.getIsChoosingRoute()) {
                map.chooseRouteEndPoints(this);

                e.consume();
            }
        });

        updateAppearance();
        dragAndDrop();
    }

    public javafx.beans.property.DoubleProperty centerXProperty() {
        return centerX;
    }

    public javafx.beans.property.DoubleProperty centerYProperty() {
        return centerY;
    }

    public Station getStation() {
        return station;
    }

    public Text getLabel() {
        return label;
    }

    public Shape getShape() {
        return visualShape;
    }

    //Hämtar antalet linjer med samma färg som är kopplade till en specifik station med den färgen som nyckel
    public Integer getLineColors(Color color) {
        if (numberOfLineColors.containsKey(color))
            return numberOfLineColors.get(color);

        else
            return 0;
    }

    //Lägger till en linje med en viss färg till en specifik station med färgen som nyckel och ökar antalet av den färgen med 1
    //Uppdaterar utseendet, om fler än en färg har linjer kopplade så ändrar den form
    public void addLineColor(Color color) {
        int currentNumber = getLineColors(color);
        numberOfLineColors.put(color, currentNumber + 1);
        updateAppearance();
    }

    //Tar bort en linje med en viss färg från en specifik station med färgen som nyckel och minskar antalet av den färgen med 1
    //Tar bort helt om det är sista linjen med den färgen
    //Uppdaterar utseendet, om färre olika färger är kopplade till stationen efter borttaget ädnrar den form
    public void removeLineColor(Color color) {
        if (numberOfLineColors.containsKey(color)) {
            int currentNumber = numberOfLineColors.get(color);

            if (currentNumber > 1)
                numberOfLineColors.put(color, currentNumber - 1);

            else
                numberOfLineColors.remove(color);
        }
        updateAppearance();
    }

    //Uppdaterar stationens x och y koordinater så länge användaren håller inne musklick
    private void dragAndDrop() {
        this.setOnMouseDragged(e -> {
            centerX.set(e.getX());
            centerY.set(e.getY());

            station.setX(e.getX());
            station.setY(e.getY());
            updateAppearance();
        });
    }

    //Uppdaterar utseendet på stationen beroende på hur många olika linjer den är kopplad med genom att kolla de olika färgerna
    //Sätter visualShape som antingen en cirkel om olika färger <= 1, eller en rektangel som blir större för varje färg om olika färger >= 2
    //Sätter visualShape som value i den observable list som Group utgör
    public void updateAppearance() {
        if (visualShape != null) {
            this.getChildren().remove(visualShape);
        }

        int numberOfLines = numberOfLineColors.size();

        if (numberOfLines <= 1) {
            Circle circle = new Circle(centerX.get(), centerY.get(), 16);
            circle.setFill(Color.WHITE);
            circle.setStroke(Color.BLACK);
            circle.setStrokeWidth(3);

            visualShape = circle;
        }
        else {
            double width = 30 + (numberOfLines * 15);
            double height = 32;

            Rectangle rectangle = new Rectangle(centerX.get() - width/2, centerY.get() - height/2, width, height);
            rectangle.setArcWidth(12);
            rectangle.setArcHeight(12);
            rectangle.setFill(Color.WHITE);
            rectangle.setStroke(Color.GREY);
            rectangle.setStrokeWidth(3);

            visualShape = rectangle;
        }

        this.getChildren().add(0, visualShape);

        label.setX(centerX.get() - (label.getLayoutBounds().getWidth() / 2));
        label.setY(centerY.get() - 25);

        this.toFront();
    }
}
