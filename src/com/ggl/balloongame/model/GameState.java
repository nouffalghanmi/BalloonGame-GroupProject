package com.ggl.balloongame.model;

import java.awt.Point;

public interface GameState {

    boolean expandBalloon(BalloonGameModel model, Point point);

    void lockScore(BalloonGameModel model);
}