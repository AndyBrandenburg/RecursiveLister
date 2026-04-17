import javax.swing.*;
import java.awt.*;
import java.io.File;

public class RecursiveListerFrame extends JFrame {

    public RecursiveListerFrame(){
        setTitle("Recursive Lister");
        setSize(700, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //Title Panel//
        JPanel titlePnl = new JPanel();
        JLabel titleLbl = new JLabel("Get the list of all files in the directory!");
        titleLbl.setHorizontalTextPosition(JLabel.CENTER);
        titleLbl.setVerticalTextPosition(JLabel.BOTTOM);
        titleLbl.setFont(titleLbl.getFont().deriveFont(24f));
        titlePnl.add(titleLbl);
        add(titlePnl, BorderLayout.NORTH);

        //Display Panel//
        JPanel displayPnl = new JPanel();
        JTextArea displayTA = new JTextArea(30, 30);
        displayPnl.add(displayTA);
        JScrollPane displaySP = new JScrollPane(displayTA);
        add(displaySP, BorderLayout.CENTER);

        //Button Panel//
        JPanel buttonPnl = new JPanel();
        buttonPnl.setLayout(new GridLayout(1, 2));

        JButton startBtn = new JButton("Start");
        startBtn.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser(new File("C:/Users/andre/IdeaProjects"));
            fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
            int result = fileChooser.showOpenDialog(this);
            if (result == JFileChooser.APPROVE_OPTION) {
                File selectedDir = fileChooser.getSelectedFile();
                String fileList = RecursiveLister.directoryLister(selectedDir);
                displayTA.setText(fileList);
            }
        });
        buttonPnl.add(startBtn);


        JButton quitBtn = new JButton("Quit");
        quitBtn.addActionListener(e -> System.exit(0));
        buttonPnl.add(quitBtn);
        add(buttonPnl, BorderLayout.SOUTH);

    }
    public static void main(String[] args) {
        RecursiveListerFrame frame = new RecursiveListerFrame();
        frame.setVisible(true);
    }
}
