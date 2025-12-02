package Calc_source;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JLabel;

public class Logic_keypad extends KeyAdapter {

    private Logic_click logic;
    private JLabel opLabel;
    private JLabel numLabel;
    private Frame frame;

    public Logic_keypad(Logic_click logic, JLabel opLabel, JLabel numLabel, Frame frame) {
        this.logic = logic;
        this.opLabel = opLabel;
        this.numLabel = numLabel;
        this.frame = frame;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        char key = e.getKeyChar();

        // 숫자 - 0~9, .
        if ((key >= '0' && key <= '9') || key == '.') {
            logic.process(String.valueOf(key), opLabel, numLabel);
        }

        // 연산자 - ÷×－＋%
        else if (key == '+' || code == KeyEvent.VK_ADD) logic.process("＋", opLabel, numLabel);
        else if (key == '-' || code == KeyEvent.VK_SUBTRACT) logic.process("－", opLabel, numLabel);
        else if (key == '*' || code == KeyEvent.VK_MULTIPLY) logic.process("×", opLabel, numLabel);
        else if (key == '/' || code == KeyEvent.VK_DIVIDE) logic.process("÷", opLabel, numLabel);
        else if (key == '%') logic.process("%", opLabel, numLabel);

        // 결과 - =
        else if (code == KeyEvent.VK_ENTER || key == '=') logic.process("=", opLabel, numLabel);

        // 지우기 - Backspace
        else if (code == KeyEvent.VK_BACK_SPACE) logic.backspace(numLabel);

        // 초기화 - AC (ESC)
        else if (code == KeyEvent.VK_ESCAPE) logic.process("AC", opLabel, numLabel);

        //numLabel 폰트 크기 조정
        frame.resizeFont(numLabel);
    }
}