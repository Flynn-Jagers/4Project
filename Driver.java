import org.openstreetmap.gui.jmapviewer.Coordinate;
import org.openstreetmap.gui.jmapviewer.JMapViewer;
import org.openstreetmap.gui.jmapviewer.MapPolygonImpl;
import org.openstreetmap.gui.jmapviewer.tilesources.OsmTileSource;

import java.util.ArrayList;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.awt.BorderLayout;
import java.awt.Image;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.BasicStroke;


public class Driver {
	private static JMapViewer map;
	private static ArrayList<TripPoint> tripPoints;
	private static IconMarker image;
	private static Image raccoon;
	private static Timer time;
	private static int index;
	
	public static void main(String[] args) throws FileNotFoundException, IOException {
		TripPoint.readFile("triplog.csv");
		raccoon = ImageIO.read(new File("raccoon.png"));
		
		JFrame frame = new JFrame("Project 4 - Flynn Jagers");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(1000, 800);
		frame.add(map, BorderLayout.CENTER);
		JPanel panel1 = new JPanel();
		Integer[] secondsList = {15,30,60,90};
		JComboBox<Integer> dropDownTimes = new JComboBox<Integer>(secondsList);
		panel1.add(dropDownTimes);
		JButton play = new JButton("Play");
		panel1.add(play);
		JCheckBox includeStops = new JCheckBox("Include Stops");
		panel1.add(includeStops);
		
		frame.add(panel1, BorderLayout.NORTH);
		
		play.addActionListener(new ActionListener(){
		@Override
		public void actionPerformed(ActionEvent e) {
			if(time != null && time.isRunning()) 
			{time.stop();}
			
			map.removeAllMapMarkers();
			map.removeAllMapPolygons();
			index = 0;
			
			if(includeStops.isSelected()) 
			{tripPoints = TripPoint.getTrip();}
			else {
				TripPoint.h2StopDetection();
				tripPoints = TripPoint.getMovingTrip();
			}
			
			//
			
			int seconds = (int) dropDownTimes.getSelectedItem();
			int delay = (seconds * 1000)/tripPoints.size();
			if(delay < 1)
			{delay = 1;}
			
			TripPoint point1 = tripPoints.get(0);
			Coordinate start = new Coordinate(point1.getLat(), point1.getLon());
			image = new IconMarker(start, raccoon);
			map.addMapMarker(image);
			
		};			

		});
	}
}

