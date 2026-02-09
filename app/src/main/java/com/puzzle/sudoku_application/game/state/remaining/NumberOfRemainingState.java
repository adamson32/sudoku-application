package com.puzzle.sudoku_application.game.state.remaining;

import android.util.Log;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class NumberOfRemainingState {
    private int remainingNumber1;
    private int remainingNumber2;
    private int remainingNumber3;
    private int remainingNumber4;
    private int remainingNumber5;
    private int remainingNumber6;
    private int remainingNumber7;
    private int remainingNumber8;
    private int remainingNumber9;

    public void increaseNumberOfRemaining(int value){
       switch (value){
           case 1: remainingNumber1++; break;
           case 2: remainingNumber2++; break;
           case 3: remainingNumber3++; break;
           case 4: remainingNumber4++; break;
           case 5: remainingNumber5++; break;
           case 6: remainingNumber6++; break;
           case 7: remainingNumber7++; break;
           case 8: remainingNumber8++; break;
           case 9: remainingNumber9++; break;
           default:
               Log.w("NumberOfRemainingStateWarning", "Unexpected value: " + value);
       }
    }

    public void decreaseNumberOfRemaining(int value){
        switch (value){
            case 1: remainingNumber1--;break;
            case 2: remainingNumber2--;break;
            case 3: remainingNumber3--;break;
            case 4: remainingNumber4--;break;
            case 5: remainingNumber5--;break;
            case 6: remainingNumber6--;break;
            case 7: remainingNumber7--;break;
            case 8: remainingNumber8--;break;
            case 9: remainingNumber9--;break;
            default:
                Log.w("NumberOfRemainingStateWarning", "Unexpected value: " + value);
        }
    }
}
