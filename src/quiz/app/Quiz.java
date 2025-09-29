
package quiz.app;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Quiz extends JFrame implements ActionListener
{
    String questions[][] = new String[10][5];
    String answers[][] = new String[10][2];
    String useranswers[][] = new String[10][1];
    JLabel qno, question;
    JRadioButton opt1, opt2, opt3, opt4;
    ButtonGroup groupoptions;
    JButton next, submit;
    public static int timer = 15;
    public static int ans_given = 0;
    public static int count = 0;
    public static int score = 0;
    String name;
    Quiz(String name)
    {
        this.name = name;
        setBounds(50, 0, 1470, 850);
        getContentPane().setBackground(Color.WHITE);
        setUndecorated(true);
        setLayout(null);
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/quiz.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1470,400, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 1470, 400);
        add(image);
        qno = new JLabel();
        qno.setBounds(100, 450, 50, 30);
        qno.setFont(new Font("Tahoma", Font.PLAIN, 24));
        add(qno);
        question = new JLabel();
        question.setBounds(150, 450, 900, 30);
        question.setFont(new Font("Tahoma", Font.PLAIN, 24));
        add(question);
        questions[0][0] = "What has to be broken before you can use it?";
        questions[0][1] = "Glass";
        questions[0][2] = "Egg";
        questions[0][3] = "Lock";
        questions[0][4] = "Seal";

        questions[1][0] = "What gets wetter the more it dries?";
        questions[1][1] = "Towel";
        questions[1][2] = "Rain";
        questions[1][3] = "Sponge";
        questions[1][4] = "Cloth";

        questions[2][0] = "The more you take, the more you leave behind. What is it?";
        questions[2][1] = "Time";
        questions[2][2] = "Footsteps";
        questions[2][3] = "Memories";
        questions[2][4] = "Shadows";

        questions[3][0] = "What can travel around the world while staying in a corner?";
        questions[3][1] = "Stamp";
        questions[3][2] = "Compass";
        questions[3][3] = "Map";
        questions[3][4] = "Coin";

        questions[4][0] = "What has hands but can’t clap?";
        questions[4][1] = "Clock";
        questions[4][2] = "Robot";
        questions[4][3] = "Doll";
        questions[4][4] = "Gloves";

        questions[5][0] = "What has one eye but cannot see?";
        questions[5][1] = "Needle";
        questions[5][2] = "Storm";
        questions[5][3] = "Camera";
        questions[5][4] = "Potato";

        questions[6][0] = "What gets sharper the more you use it?";
        questions[6][1] = "Mind";
        questions[6][2] = "Knife";
        questions[6][3] = "Pencil";
        questions[6][4] = "Skill";

        questions[7][0] = "What has a head, a tail, but no body?";
        questions[7][1] = "Snake";
        questions[7][2] = "Coin";
        questions[7][3] = "Worm";
        questions[7][4] = "Comet";

        questions[8][0] = "What comes down but never goes up?";
        questions[8][1] = "Rain";
        questions[8][2] = "Snow";
        questions[8][3] = "Age";
        questions[8][4] = "Tears";

        questions[9][0] = "What can you catch but not throw?";
        questions[9][1] = "Cold";
        questions[9][2] = "Ball";
        questions[9][3] = "Shadow";
        questions[9][4] = "Fish";

        answers[0][1] = "Egg";
        answers[1][1] = "Towel";
        answers[2][1] = "Footsteps";
        answers[3][1] = "Stamp";
        answers[4][1] = "Clock";
        answers[5][1] = "Needle";
        answers[6][1] = "Mind";
        answers[7][1] = "Coin";
        answers[8][1] = "Rain";
        answers[9][1] = "Cold";

        opt1 = new JRadioButton();
        opt1.setBounds(170, 520, 700, 30);
        opt1.setBackground(Color.WHITE);
        opt1.setFont(new Font("Dialog", Font.PLAIN, 20));
        add(opt1);
        opt2 = new JRadioButton();
        opt2.setBounds(170, 560, 700, 30);
        opt2.setBackground(Color.WHITE);
        opt2.setFont(new Font("Dialog", Font.PLAIN, 20));
        add(opt2);
        opt3 = new JRadioButton();
        opt3.setBounds(170, 600, 700, 30);
        opt3.setBackground(Color.WHITE);
        opt3.setFont(new Font("Dialog", Font.PLAIN, 20));
        add(opt3);
        opt4 = new JRadioButton();
        opt4.setBounds(170, 640, 700, 30);
        opt4.setBackground(Color.WHITE);
        opt4.setFont(new Font("Dialog", Font.PLAIN, 20));
        add(opt4);
        groupoptions = new ButtonGroup();
        groupoptions.add(opt1);
        groupoptions.add(opt2);
        groupoptions.add(opt3);
        groupoptions.add(opt4);
        next = new JButton("Next");
        next.setBounds(850, 720, 150, 30);
        next.setFont(new Font("Tahoma", Font.PLAIN, 18));
        next.setBackground(new Color(22, 99, 54));
        next.setForeground(Color.WHITE);
        next.addActionListener(this);
        add(next);

        submit = new JButton("Submit");
        submit.setBounds(1050, 720, 150, 30);
        submit.setForeground(Color.BLACK);
        submit.setFont(new Font("Tahoma", Font.PLAIN, 18));
        submit.setBackground(new Color(255, 215, 0));
        submit.addActionListener(this);
        submit.setEnabled(false);
        add(submit);
        start(count);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae)
    {
        if (ae.getSource() == next)
        {
            repaint();
            opt1.setEnabled(true);
            opt2.setEnabled(true);
            opt3.setEnabled(true);
            opt4.setEnabled(true);
            ans_given = 1;
            if (groupoptions.getSelection() == null)
            {
                useranswers[count][0] = "";
            }
            else
            {
                useranswers[count][0] = groupoptions.getSelection().getActionCommand();
            }
            if (count == 8)
            {
                next.setEnabled(false);
                submit.setEnabled(true);
            }            count++;
            start(count);
        }
        else if (ae.getSource() == submit)
        {
            ans_given = 1;
            if (groupoptions.getSelection() == null)
            {
                useranswers[count][0] = "";
            }
            else
            {
                useranswers[count][0] = groupoptions.getSelection().getActionCommand();
            }
            for (int i = 0; i < useranswers.length; i++)
            {
                if (useranswers[i][0].equals(answers[i][1]))
                {
                    score += 10;
                }
                else
                {
                    score += 0;
                }
            }
            setVisible(false);
            new Score(name, score);
        }
    }
public void paint(Graphics g)
{
    super.paint(g);
    String time = "Time left - " + timer + " seconds";
    g.setColor(Color.RED);
    g.setFont(new Font("Tahoma", Font.BOLD, 25));
    if (timer > 0)
    {
        g.drawString(time, 900, 500);
    }
    else
    {
        g.drawString("Times up!!", 900, 500);
    }
    timer--;
    try
    {            Thread.sleep(1000);
        repaint();
    }
    catch (Exception e)
    {
        e.printStackTrace();
    }
if (ans_given == 1)
{
    ans_given = 0;
    timer = 15;
}
else if (timer < 0)
{            timer = 15;
    opt1.setEnabled(true);
    opt2.setEnabled(true);
    opt3.setEnabled(true);
    opt4.setEnabled(true);
    if (count == 8)
    {
        next.setEnabled(false);
        submit.setEnabled(true);
    }
    if (count == 9)
    {
        if (groupoptions.getSelection() == null)
        {
            useranswers[count][0] = "";
        }
        else
        {
            useranswers[count][0] = groupoptions.getSelection().getActionCommand();
        }
        for (int i = 0; i < useranswers.length; i++)
        {
            if (useranswers[i][0].equals(answers[i][1]))
            {
                score += 10;
            }
            else
            {
                score += 0;
            }
        }
        setVisible(false);
        new Score(name, score);
    }
    else
    {
        if (groupoptions.getSelection() == null)
        {
            useranswers[count][0] = "";
        }
        else
        {
            useranswers[count][0] = groupoptions.getSelection().getActionCommand();
        }
        count++;
        start(count);
    }
}
}
public void start(int count)
{
    qno.setText("" + (count + 1) + ". ");
    question.setText(questions[count][0]);
    opt1.setText(questions[count][1]);
    opt1.setActionCommand(questions[count][1]);
    opt2.setText(questions[count][2]);
    opt2.setActionCommand(questions[count][2]);
    opt3.setText(questions[count][3]);
    opt3.setActionCommand(questions[count][3]);
    opt4.setText(questions[count][4]);
    opt4.setActionCommand(questions[count][4]);
    groupoptions.clearSelection();
}
public static void main(String[] args)
{
    new Quiz("User");
}

}

