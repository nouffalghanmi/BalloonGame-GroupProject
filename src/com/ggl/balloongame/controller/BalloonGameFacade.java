package com.ggl.balloongame.controller;
import com.ggl.balloongame.model.Balloon;
import com.ggl.balloongame.model.BalloonGameModel;
import com.ggl.balloongame.model.GameObserver;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Point;

public class BalloonGameFacade {

    private final BalloonGameModel model;

    public BalloonGameFacade() {
        this.model = new BalloonGameModel();
    }
       
    public void attach(GameObserver observer) {
        model.attach(observer);
    }

    public void detach(GameObserver observer) {
        model.detach(observer);
    }

    public void startNewGame(int count) {
        model.initialize();
        model.createBalloons(count);
        model.calculateScore();
    }

    public void lockScore() {
        model.setGameOver(true);
        model.calculateScore();
        model.updateHighScore();
    }

    public boolean expandBalloon(Point point) {

        if (!model.isGameOver()) {

            Balloon balloon = model.getValidBalloon(point);

            if (balloon != null) {
                balloon.expand();
                model.isTouching();
                model.calculateScore();

                return true;
            }
        }

        return false;
    }


    public int getScore() {
        return model.getScore();
    }

    public int getHighScore() {
        return model.getHighScore();
    }

    public Dimension getDrawingPanelDimension() {
        return model.getDrawingPanelDimension();
    }


    public void drawValidBalloons(Graphics g) {
        for (Balloon balloon : model.getValidBalloons()) {
            balloon.draw(g);
        }
    }

    public void drawPoppedBalloons(Graphics g) {
        for (Balloon balloon : model.getPoppedBalloons()) {
            g.setColor(Color.LIGHT_GRAY);

            Point p = balloon.getCenterPoint();
            int radius = balloon.getRadius();
            int diameter = radius + radius;

            g.fillOval(p.x - radius, p.y - radius, diameter, diameter);
        }
    }

}