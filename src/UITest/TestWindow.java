package UITest;

import App.Wall.Wall;
import Graphics.Formwork.DrawRectangleFooting;
import Graphics.Formwork.DrawWall;
import Graphics.Shared.V_RAM;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.event.*;
/*
Třída se stará pouze o testovací provoz pro vykreslování a zkoušení zpracováváí vstupů zadaných uživatelem.
 */

public class TestWindow extends JPanel {

    private ImagePanel imagePanel;
    private JTextField textFieldLength;
    private JTextField textFieldWidth;
    private JTextField textFieldHeight;
    private JScrollBar optionPane;

    private V_RAM vram;

    public TestWindow(){

        initialize();
        vram = new V_RAM(1000, 1000);
        //NumbersRasterMap charMap = new NumbersRasterMap();
        imagePanel.setImage(vram.getImage());
    }

    private void initialize(){


        setLayout(null);
        setFocusable(true);
        requestFocusInWindow();

        imagePanel = new ImagePanel();
        imagePanel.setBounds(0,120,1600,800);
        this.add(imagePanel);


        //send dimensionsFooting
        JButton button1 = new JButton();
        button1.setBounds(200,30,150,30);
        button1.setText("Generuj Patku");

        button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                DrawRectangleFooting drawing = new DrawRectangleFooting(getLengthFromField(),getWidthFromField(),getHeightFromField());
                imagePanel.setImage(drawing.getVram().getImage());
            }
        });
        this.add(button1);

        //send dimensionsFooting
        JButton button3 = new JButton();
        button3.setBounds(200,70,150,30);
        button3.setText("Generuj Stěnu");

        button3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                Wall w = new Wall(getLengthFromField(),getHeightFromField(),getWidthFromField());

                DrawWall dw = null;
                try {
                    dw = new DrawWall(w,0,0,500,0.1f);
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
                imagePanel.setImage(dw.getVram().getImage());
            }
        });
        this.add(button3);

        //save image as PNG
        JButton button2 = new JButton();
        button2.setBounds(10,30,120,30);
        button2.setText("Uložit as .PNG");
        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveImageAsPNG();
            }
        });
        this.add(button2);


        //input Length
        textFieldLength = new JTextField();
        textFieldLength.setEditable(true);
        textFieldLength.setBounds(360,45,100,30);
        this.add(textFieldLength);

        JLabel labelLength = new JLabel();
        labelLength.setBounds(360,20,100,30);
        labelLength.setText("Délka: mm");
        this.add(labelLength);

        //input Width
        textFieldWidth = new JTextField();
        textFieldWidth.setEditable(true);
        textFieldWidth.setBounds(470,45,100,30);
        this.add(textFieldWidth);

        JLabel labelWidth = new JLabel();
        labelWidth.setBounds(470,20,100,30);
        labelWidth.setText("Šířka: mm");
        this.add(labelWidth);

        //input Height
        textFieldHeight = new JTextField();
        textFieldHeight.setEditable(true);
        textFieldHeight.setBounds(580,45,100,30);
        this.add(textFieldHeight);

        JLabel labelHeight = new JLabel();
        labelHeight.setBounds(580,20,100,30);
        labelHeight.setText("Výška: mm");
        this.add(labelHeight);

        JFrame frame = new JFrame("Raster Graphics");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().add(this);
        frame.setSize(1600, 1000);
        frame.setResizable(true);
        frame.setVisible(true);
    }

    private void openImage(){

        String userDir = System.getProperty("user.home");
        JFileChooser fc = new JFileChooser(userDir +"/ideaProjects/BP_Urbanik/output");
        fc.setDialogTitle("Load Image");

        if (fc.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {

            File file = fc.getSelectedFile();

            try {

                BufferedImage temp = ImageIO.read(file);

                if(temp != null){

                    vram = new V_RAM(temp);
                    imagePanel.setImage(vram.getImage());


                }else {

                    JOptionPane.showMessageDialog(null, "Unable to load image", "Open image: ", JOptionPane.ERROR_MESSAGE);
                }

            }catch (IOException e){

                e.printStackTrace();
            }
        }
    }

    private void saveImageAsPNG(){

        String userDir = System.getProperty("user.home");
        JFileChooser fc = new JFileChooser(userDir +"/ideaProjects/RasterGraphics2025-master/Obrazky GALP");
        fc.setDialogTitle("Save Image as PNG");

        if (fc.showSaveDialog(null) == JFileChooser.APPROVE_OPTION) {

            File file = fc.getSelectedFile();

            String fname = file.getAbsolutePath();

            if(!fname.endsWith(".png") ) file = new File(fname + ".png");

            try {

                ImageIO.write(imagePanel.getImage(), "png", file);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private int getLengthFromField() {
        return Integer.parseInt(textFieldLength.getText());
    }
    private int getWidthFromField() {
        return Integer.parseInt(textFieldWidth.getText());
    }
    private int getHeightFromField() {
        return Integer.parseInt(textFieldHeight.getText());
    }

    static void main(String[] args) {

        new TestWindow();
    }
}
