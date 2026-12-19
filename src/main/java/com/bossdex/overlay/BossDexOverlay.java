package com.bossdex.overlay;

import net.runelite.client.ui.overlay.Overlay;
import java.awt.AlphaComposite;
import net.runelite.client.ui.overlay.RenderableEntity;

import java.awt.*;

// TODO: The main overlay for the application to see collections etc.
public class BossDexOverlay extends Overlay
{
	@Override
	public Dimension render(Graphics2D graphics)
	{
		// TODO: figure out how I can paint the background and reduce opacity.
		graphics.setBackground(Color.BLACK);
		graphics.drawString("hej på dig", 20, 20);
		graphics.drawRect(0, 0, 500, 200);
		return null;
	}

	public void drawDim(Graphics2D g, Rectangle canvas)
	{
		g.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.55f));
		g.setColor(Color.BLACK);
		g.fillRect(canvas.x, canvas.y, canvas.width, canvas.height);
		g.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f));
	}
}
