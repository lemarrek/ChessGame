package main;

import controller.ChessController;
import model.Board;
import view.ChessView;

public class Main {
    public static void main(String[] args) {
        Board board = new Board();
        ChessView view = new ChessView();
        ChessController controller = new ChessController(board, view);
    }
}
