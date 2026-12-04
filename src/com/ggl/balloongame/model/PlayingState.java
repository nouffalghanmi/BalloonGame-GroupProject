package com.ggl.balloongame.model;

import java.awt.Point;

public class PlayingState implements GameState {

    @Override
    public boolean expandBalloon(BalloonGameModel model, Point point) {
        Balloon balloon = model.getValidBalloon(point);

        if (balloon != null) {
            balloon.expand();
            model.isTouching();
            model.calculateScore();
            return true;
        }

        return false;
    }

    @Override
    public void lockScore(BalloonGameModel model) {
        model.setGameOver(true);
        model.calculateScore();
        model.updateHighScore();
    }
}