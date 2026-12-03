package com.ggl.balloongame.view;

import com.ggl.balloongame.controller.BalloonGameFacade;
import com.ggl.balloongame.controller.BalloonListener;
import com.ggl.balloongame.model.GameObserver;
import java.awt.Graphics;
import javax.swing.JPanel;

public class DrawingPanel extends JPanel implements GameObserver {

	private static final long serialVersionUID = 1L;
	
	private final BalloonGameFacade facade;

		public DrawingPanel(BalloonGameFacade facade) {
		this.facade = facade;
		this.setPreferredSize(facade.getDrawingPanelDimension());
		this.addMouseListener(new BalloonListener(facade));

		facade.attach(this);
	
}

        @Override
	public void update() {
		repaint();            
	}
	
		@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);

		facade.drawValidBalloons(g);
		facade.drawPoppedBalloons(g);
	}
	}
