package Calc_source;

import java.math.BigDecimal;
import java.math.RoundingMode;
import javax.swing.JLabel;

public class Logic_click {
    private BigDecimal storedNum = BigDecimal.ZERO;    // 연산 전 Num
    private String operator = "";                      // 연산자 (+, -, *, /)
    private boolean isNewNum = true;                   // 새 Num 입력 대기 
    private BigDecimal lastNum = BigDecimal.ZERO;      // 마지막 입력 Num

    public void process(String text, JLabel opLabel, JLabel numLabel) {
        
        System.out.println("[Clicked] " + text);

        // 숫자 - 0~9, .
        if ("0123456789.".contains(text)) {
            if (isNewNum) {
                numLabel.setText(text);
                isNewNum = false;
            } else {
                String currentText = numLabel.getText();
                // 콤마 제거
                if (text.equals(".") && currentText.contains(".")) {
                    return;
                }
                numLabel.setText(currentText + text);
            }
        }
        
        // 초기화 - AC
        else if (text.equals("AC")) {
            numLabel.setText("0");
            opLabel.setText("");
            storedNum = BigDecimal.ZERO;
            operator = "";
            isNewNum = true;
            lastNum = BigDecimal.ZERO;
        }
        
        // 부호변경 - ±
        else if (text.equals("±")) {
            BigDecimal num = new BigDecimal(numLabel.getText());
            numLabel.setText(format(num.negate()));
        }
        
        // 퍼센트 - %
        else if (text.equals("%")) {
            BigDecimal num = new BigDecimal(numLabel.getText());
            numLabel.setText(format(num.divide(new BigDecimal("100"))));
        }
        
        // 연산자 - ÷×－＋
        else if ("÷×－＋".contains(text)) {
            storedNum = new BigDecimal(numLabel.getText());
            operator = text;
            opLabel.setText(operator);
            isNewNum = true;
        }
        
        // 결과 - =
        else if (text.equals("=")) {
            if (!isNewNum) {
                lastNum = new BigDecimal(numLabel.getText());
            }

            BigDecimal result = BigDecimal.ZERO;

            switch (operator) {
                case "＋": result = storedNum.add(lastNum); break;
                case "－": result = storedNum.subtract(lastNum); break;
                case "×": result = storedNum.multiply(lastNum); break;
                case "÷": 
                    if (lastNum.compareTo(BigDecimal.ZERO) != 0) {
                        result = storedNum.divide(lastNum, 15, RoundingMode.HALF_UP);
                    } else {
                        result = BigDecimal.ZERO; 
                    }
                    break;
                default: result = lastNum;
            }
            
            numLabel.setText(format(result));
            opLabel.setText("=");
            
            storedNum = result; 
            isNewNum = true; 
        }
    }

    // 지우기 - Backspace
    public void backspace(JLabel numLabel) {
        String text = numLabel.getText();
        System.out.println("[Backspace] " + text);

        if(!text.equals("0")) {
            if (text.length() > 1) {
                numLabel.setText(text.substring(0, text.length() - 1));
            } else {
                numLabel.setText("0");
                isNewNum = true;
            }
        }
    }

    // 소수점 다듬기 
    private String format(BigDecimal d) {
        return d.stripTrailingZeros().toPlainString();
    }
}