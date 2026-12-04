package com.ggl.balloongame.model;

import java.awt.Point;

public class GameOverState implements GameState {

    @Override
    public boolean expandBalloon(BalloonGameModel model, Point point) {
        return false;
    }

    @Override
    public void lockScore(BalloonGameModel model) {

    }
}