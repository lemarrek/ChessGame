package model;

public class Board {
	private Square[][] board;
	
	public Board() {
		board = new Square[8][8];
		initBoard();
		printBoard();
	}

	private void initBoard() {
		Color ColorSquare=Color.WHITE;
		for (int row=0; row<8; row++) {
			for (int col=0; col<8; col++) {
				if((row%2==0 && col%2==1)||(row%2==1 && col%2==0)) {
					ColorSquare=Color.BLACK;
				} else if ((row%2==0 && col%2==0)||(row%2==1 && col%2==1)) {
					ColorSquare=Color.WHITE;
				}
				board[row][col]=new Square(row, col, null, ColorSquare);
			}
		}
		initializePieces();
	}

	private void initializePieces(){
		// Initialize pawns
		for (int col = 0; col < 8; col++) {
			board[1][col].setPiece(Piece.BLACKPAWN);
			board[6][col].setPiece(Piece.WHITEPAWN);
		}
		// Initialize other pieces
		Piece[] whitePieces = {
			Piece.WHITEROOK, Piece.WHITEKNIGHT, Piece.WHITEBISHOP, Piece.WHITEQUEEN,
			Piece.WHITEKING, Piece.WHITEBISHOP, Piece.WHITEKNIGHT, Piece.WHITEROOK
		};
		Piece[] blackPieces = {
			Piece.BLACKROOK, Piece.BLACKKNIGHT, Piece.BLACKBISHOP, Piece.BLACKQUEEN,
			Piece.BLACKKING, Piece.BLACKBISHOP, Piece.BLACKKNIGHT, Piece.BLACKROOK
		};
		for (int col = 0; col < 8; col++) {
			board[0][col].setPiece(blackPieces[col]);
			board[7][col].setPiece(whitePieces[col]);
		}
	}
	
	private void printBoard() {
	    System.out.println("  -------------------");
	    for (int row = 0; row < 8; row++) {
	        System.out.print((8 - row) + " | ");
	        for (int col = 0; col < 8; col++) {
	            Square square = board[row][col];
	            if (square.getPiece() != null) {
	                switch (square.getPiece().getName()) {
	                    case "PAWN":
	                        System.out.print("P ");
	                        break;
	                    case "ROOK":
	                        System.out.print("R ");
	                        break;
	                    case "KNIGHT":
	                        System.out.print("N ");
	                        break;
	                    case "BISHOP":
	                        System.out.print("B ");
	                        break;
	                    case "QUEEN":
	                        System.out.print("Q ");
	                        break;
	                    case "KING":
	                        System.out.print("K ");
	                        break;
	                }
	            } else {
	                if (square.getColor() == Color.WHITE) {
	                    System.out.print("O ");
	                } else {
	                    System.out.print("X ");
	                }
	            }
	        }
	        System.out.println("|");
	    }
	    System.out.println("  -------------------");
	    System.out.println("    A B C D E F G H");
	}
}
