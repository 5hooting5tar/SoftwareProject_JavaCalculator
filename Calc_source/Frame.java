package Calc_source;

import java.awt.Color;
import java.awt.Font;
import java.awt.Dimension;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.border.Border;
import javax.swing.BorderFactory;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Frame {
    // 프레임 실행
    public Frame() {
        prepareFrame();
    }

    // 폰트 크기 조절 (numLabel 전용)
    public void resizeFont(JLabel label) {
        String fontName = "Malgun Gothic";
        int style = java.awt.Font.BOLD;
        int defaultSize = 50; 
        int textLength = label.getText().length();
        int newSize = defaultSize;

        if (textLength > 7) {
            newSize = defaultSize - (textLength - 7) * 4;
        }
        if (newSize < 20) newSize = 20;

        label.setFont(new java.awt.Font(fontName, style, newSize));
    }

    private void prepareFrame() {
        // Frame 기초 설정
        JFrame frame = new JFrame("계산기");
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        Logic_click logic = new Logic_click();

        JPanel panel = new JPanel();
        panel.setBackground(new Color(50, 50, 50));
        panel.setLayout(null);
        panel.setPreferredSize(new Dimension(300, 400));

        // 숫자 라벨 (R)
        JLabel numLabel = new JLabel("0");
        numLabel.setBounds(60, 0, 230, 100); 
        numLabel.setHorizontalAlignment(JLabel.RIGHT);
        numLabel.setFont(new Font("Malgun Gothic", Font.BOLD, 50));
        numLabel.setForeground(Color.WHITE);

        numLabel.addMouseListener(new MouseAdapter() { // 마우스 클릭 이벤트 처리
            @Override
            public void mousePressed(MouseEvent e) {
                logic.backspace(numLabel);
                resizeFont(numLabel);
            }
        });
        panel.add(numLabel);

        // 연산자 라벨 (L)
        JLabel opLabel = new JLabel("");
        opLabel.setBounds(10, 0, 50, 100);
        opLabel.setHorizontalAlignment(JLabel.LEFT); 
        opLabel.setFont(new Font("Malgun Gothic", Font.BOLD, 30));
        opLabel.setForeground(Color.WHITE);

        opLabel.addMouseListener(new MouseAdapter() { // 마우스 클릭 이벤트 처리
            @Override
            public void mousePressed(MouseEvent e) {
                logic.backspace(numLabel);
                resizeFont(numLabel);
            }
        });
        panel.add(opLabel);

        // 키보드 (keypad) 연결
        Logic_keypad keypad = new Logic_keypad(logic, opLabel, numLabel, this);
        frame.addKeyListener(keypad);
        frame.setFocusable(true);
        frame.requestFocus();

        // 버튼 배치
        String[] btnNames = {
            "AC", "±", "%", "÷",
            "7", "8", "9", "×",
            "4", "5", "6", "－",
            "1", "2", "3", "＋",
            "0",      ".", "="
        };

        int w = 75; int h = 60;
        int startY = 100;
        Border gridBorder = BorderFactory.createLineBorder(new Color(50, 50, 50), 1);

        // 버튼 설정 (디자인, 생성)
        for (int i = 0; i < btnNames.length; i++) {
            JButton btn = new JButton(btnNames[i]);
            
            btn.setFont(new Font("Malgun Gothic", Font.BOLD, 25));
            btn.setBorder(gridBorder);
            btn.setFocusable(false); 
            btn.setFocusPainted(false);

            String text = btnNames[i];
            btn.setOpaque(true);
            btn.setForeground(Color.WHITE);

            // 버튼 색상 개별설정
            if ("＋－×÷=".contains(text)) { 
                btn.setBackground(new Color(255, 160, 10)); 
            } else if ("AC±%".contains(text)) { 
                btn.setBackground(new Color(70, 70, 70)); 
            } else { 
                btn.setBackground(new Color(100, 100, 100)); 
            }

            if (text.equals("0")) btn.setBounds(0, startY + (4 * h), w * 2, h);
            else if (text.equals(".")) btn.setBounds(w * 2, startY + (4 * h), w, h);
            else if (text.equals("=")) btn.setBounds(w * 3, startY + (4 * h), w, h);
            else {
                int row = i / 4;
                int col = i % 4;
                btn.setBounds(col * w, startY + (row * h), w, h);
            }
            
            btn.addActionListener(new ActionListener() { // 마우스 클릭 이벤트 처리
                @Override
                public void actionPerformed(ActionEvent e) {
                    logic.process(e.getActionCommand(), opLabel, numLabel);
                    resizeFont(numLabel);
                }
            });
            panel.add(btn);
        }
        frame.add(panel);
        frame.pack();
        frame.setVisible(true);
    }
}