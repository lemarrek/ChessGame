package controller;

import model.Board;
import view.ChessView;

public class ChessController {
    private Board board;
    private ChessView view;

    public ChessController(Board b, ChessView v) {
        this.board=b;
        this.view=v;
    }

    
}
