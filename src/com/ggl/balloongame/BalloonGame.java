package com.ggl.balloongame;

import com.ggl.balloongame.controller.BalloonGameFacade;
import com.ggl.balloongame.model.BalloonGameModel;
import com.ggl.balloongame.view.BalloonGameFrame;
import javax.swing.SwingUtilities;


public class BalloonGame implements Runnable {

	public static void main(String[] args) {
		SwingUtilities.invokeLater(new BalloonGame());
	}

		@Override
	public void run() {
		BalloonGameModel model = new BalloonGameModel();
		BalloonGameFacade facade = new BalloonGameFacade(model);
		new BalloonGameFrame(facade);
	}

}
