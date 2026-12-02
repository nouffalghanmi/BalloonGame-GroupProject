package com.ggl.balloongame.view;

import com.ggl.balloongame.controller.BalloonGameFacade;
import com.ggl.balloongame.controller.BalloonListener;
import java.awt.Graphics;
import javax.swing.JPanel;

public class DrawingPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	
	private final BalloonGameFacade facade;

		public DrawingPanel(BalloonGameFrame view, BalloonGameFacade facade) {
		this.facade = facade;
		this.setPreferredSize(facade.getDrawingPanelDimension());
		this.addMouseListener(new BalloonListener(view, facade));
	
}
	
		@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);

		facade.drawValidBalloons(g);
		facade.drawPoppedBalloons(g);
	}
	}
