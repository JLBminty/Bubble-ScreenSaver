/*
 * Simple application with just a button and a display panel
 */
package bubbles;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

@SuppressWarnings("serial")
public class Main extends JFrame {

	Main() {
		super("Bubbles");
		BubbleManager bubbleManager = new BubbleManager(1000, 800, 1L);
		//for (int index = 0; index < 10; ++index) {
			bubbleManager.add();
		//}
		BubbleDisplay bubbleDisplay = new BubbleDisplay(bubbleManager);
		setLayout(new BorderLayout());
		JPanel controlPanel = new JPanel(new FlowLayout());
		JButton moreBubbles = new JButton("Add bubbles");
		moreBubbles.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				bubbleManager.add();
				bubbleDisplay.repaint();
			}
		});
		controlPanel.add(moreBubbles);
		add(controlPanel, BorderLayout.SOUTH);
		add(bubbleDisplay, BorderLayout.CENTER);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(new Dimension(1200, 1000));
		new Thread(bubbleManager).start();
		new Timer(40, new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent ignored) {
				bubbleDisplay.repaint();				
			}
		}).start();
	}

	public static void main(String[] args) {
		new Main().setVisible(true);
		
	}

}
