package com.ggl.balloongame.model;

import java.awt.Dimension;
import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

public class BalloonGameModel {
	
	private GameState state = new PlayingState();
	private int highScore, score;
	
	private final Dimension drawingPanelDimension;
	private final List<Balloon> validBalloons;
	private final List<Balloon> poppedBalloons;
	private final Balloon[] balloonPrototypes;
	private final BalloonFactory balloonFactory;
	private final List<GameObserver> observers;

	public BalloonGameModel() {
		this.highScore = 0;
		this.score = 0;
		this.validBalloons = new ArrayList<>();
		this.poppedBalloons = new ArrayList<>();
		this.drawingPanelDimension = new Dimension(800, 640);
		this.observers = new ArrayList<>();

		this.balloonFactory =
                new BalloonFactory();

		this.balloonPrototypes = new Balloon[] {
			balloonFactory.getBalloon("RED"),
        	balloonFactory.getBalloon("BLUE"),
        	balloonFactory.getBalloon("MAGENTA")
		};
	}
	
		// Observer pattern: Subject methods 

	public void attach(GameObserver observer) {
		if (observer != null && !observers.contains(observer)) {
			observers.add(observer);
		}
	}

	public void detach(GameObserver observer) {
		observers.remove(observer);
	}

	public void notifyObservers() {
		for (GameObserver observer : observers) {
			observer.update();
		}
	}

	// --------------------------------------------------------
	
	public void initialize() {
		this.validBalloons.clear();
		this.poppedBalloons.clear();
		updateHighScore();
		this.score = 0;
		setGameOver(false);
	}
	
	public void createBalloons(int count) {
		int border = 150;
		int doubleBorder = border + border;

		int index = 0;

		while (index < count) {
			int prototypeIndex = (int) (Math.random() * balloonPrototypes.length);
			int x = (int) (Math.random()
					* (drawingPanelDimension.width - doubleBorder) + border);
			int y = (int) (Math.random()
					* (drawingPanelDimension.height - doubleBorder) + border);
			Balloon balloon = balloonPrototypes[prototypeIndex].clone();
			
			balloon.setCenterPoint(new Point(x, y));
            balloon = new ShadowBalloonDecorator(balloon);
			if (!isTouching(balloon)) {
				validBalloons.add(balloon);
				index++;
			}
		}
	}
	
	private boolean isTouching(Balloon balloon) {
		for (Balloon existing : validBalloons) {
			if (existing.isTouching(balloon)) {
				return true;
			}
		}
		
		return false;
	}
	
	public boolean isTouching() {
		boolean isTouching = false;
		
		int i = validBalloons.size() - 1;
		while (i >= 0) {
			
			int j = validBalloons.size() - 1;
			while (j >= 0) {
				if (i != j) {
					Balloon balloon1 = validBalloons.get(i);
					Balloon balloon2 = validBalloons.get(j);
					if (balloon1.isTouching(balloon2)) {
					    setGameOver(true);
						isTouching = true;
						poppedBalloons.add(balloon1);
						poppedBalloons.add(balloon2);
						validBalloons.remove(i);
						validBalloons.remove(j);
					}
				}
				j--;
			}
			i--;
		}

		return isTouching;
	}
	
	public void calculateScore() {
		int increment = 0;
		for (Balloon balloon : validBalloons) {
			increment += balloon.getSize();
		}
		
		int decrement = 0;
		for (Balloon balloon : poppedBalloons) {
			decrement += balloon.getSize();
		}
		
		this.score = increment - decrement;
		notifyObservers();
	}
	
	public void updateHighScore() {
		this.highScore = Math.max(score, highScore);
		notifyObservers();
	}

	public void setGameOver(boolean gameOver) {
    if (gameOver) {
        state = new GameOverState();
    } else {
        state = new PlayingState();
    }
}
	
	public boolean isGameOver() {
    return state instanceof GameOverState;
}

public boolean expandBalloon(Point point) {
		return state.expandBalloon(this, point);
	}

	public void lockScore() {
		state.lockScore(this);
	}

	public Dimension getDrawingPanelDimension() {
		return drawingPanelDimension;
	}

	public int getHighScore() {
		return highScore;
	}

	public int getScore() {
		return score;
	}
	
	public Balloon getValidBalloon(Point point) {
		for (Balloon balloon : validBalloons) {
			int radius = balloon.getRadius();
			Point centerPoint = balloon.getCenterPoint();
			double distance = Point.distance(point.x, point.y, centerPoint.x,
					centerPoint.y);
			if (distance <= radius) {
				return balloon;
			}
		}
		
		return null;
	}

	public List<Balloon> getValidBalloons() {
		return validBalloons;
	}

	public List<Balloon> getPoppedBalloons() {
		return poppedBalloons;
	}
	
}
