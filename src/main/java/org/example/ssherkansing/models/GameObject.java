package org.example.ssherkansing.models;

import javafx.scene.shape.Shape;

public abstract class GameObject {
    protected Shape view;
    protected double x, y;

    public GameObject(Shape view, double x, double y) {
        this.view = view;
        this.x = x;
        this.y = y;
        updateView();
    }

    public void setPositie(double x, double y) {
        this.x = x;
        this.y = y;
        updateView();
    }

    private void updateView() {
        view.setLayoutX(x);
        view.setLayoutY(y);
    }

    public Shape getView() { return view; }
    public abstract void update();
}