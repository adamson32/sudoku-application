package com.puzzle.sudoku_application.game.state.remaining;

import android.widget.TextView;

public class NumberOfRemainingManager {

    private final TextView remainingNumber1;
    private final TextView remainingNumber2;
    private final TextView remainingNumber3;
    private final TextView remainingNumber4;
    private final TextView remainingNumber5;
    private final TextView remainingNumber6;
    private final TextView remainingNumber7;
    private final TextView remainingNumber8;
    private final TextView remainingNumber9;


    public NumberOfRemainingManager(TextView remainingNumber1, TextView remainingNumber2,
                                    TextView remainingNumber3, TextView remainingNumber4,
                                    TextView remainingNumber5, TextView remainingNumber6,
                                    TextView remainingNumber7, TextView remainingNumber8,
                                    TextView remainingNumber9) {
        this.remainingNumber1 = remainingNumber1;
        this.remainingNumber2 = remainingNumber2;
        this.remainingNumber3 = remainingNumber3;
        this.remainingNumber4 = remainingNumber4;
        this.remainingNumber5 = remainingNumber5;
        this.remainingNumber6 = remainingNumber6;
        this.remainingNumber7 = remainingNumber7;
        this.remainingNumber8 = remainingNumber8;
        this.remainingNumber9 = remainingNumber9;
    }


    public void updateRemainingNumber1(int remainingNumber) {
        remainingNumber1.setText(String.valueOf(remainingNumber));
    }

    public void updateRemainingNumber2(int remainingNumber) {
        remainingNumber2.setText(String.valueOf(remainingNumber));
    }

    public void updateRemainingNumber3(int remainingNumber) {
        remainingNumber3.setText(String.valueOf(remainingNumber));
    }

    public void updateRemainingNumber4(int remainingNumber) {
        remainingNumber4.setText(String.valueOf(remainingNumber));
    }

    public void updateRemainingNumber5(int remainingNumber) {
        remainingNumber5.setText(String.valueOf(remainingNumber));
    }

    public void updateRemainingNumber6(int remainingNumber) {
        remainingNumber6.setText(String.valueOf(remainingNumber));
    }

    public void updateRemainingNumber7(int remainingNumber) {
        remainingNumber7.setText(String.valueOf(remainingNumber));
    }

    public void updateRemainingNumber8(int remainingNumber) {
        remainingNumber8.setText(String.valueOf(remainingNumber));
    }

    public void updateRemainingNumber9(int remainingNumber) {
        remainingNumber9.setText(String.valueOf(remainingNumber));
    }
}
