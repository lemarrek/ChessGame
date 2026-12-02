package model;

import java.util.Scanner;

public class Board {
	private Square[][] board;
	
	public Board() {
		board = new Square[8][8];
		initBoard();
		printBoard();
		//debugDeplacements();
	}

	public Square getSquare(int row, int col) {
    	return board[row][col];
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

	private void initializePieces() {
		// Pions
		for (int col = 0; col < 8; col++) {
			board[1][col].setPiece(Piece.WHITEPAWN);
			board[6][col].setPiece(Piece.BLACKPAWN);
		}
		// Pièces blanches
		Piece[] whitePieces = {
			Piece.WHITEROOK, Piece.WHITEKNIGHT, Piece.WHITEBISHOP,
			Piece.WHITEQUEEN, Piece.WHITEKING, Piece.WHITEBISHOP,
			Piece.WHITEKNIGHT, Piece.WHITEROOK
		};
		// Pièces noires
		Piece[] blackPieces = {
			Piece.BLACKROOK, Piece.BLACKKNIGHT, Piece.BLACKBISHOP,
			Piece.BLACKQUEEN, Piece.BLACKKING, Piece.BLACKBISHOP,
			Piece.BLACKKNIGHT, Piece.BLACKROOK
		};
		for (int col = 0; col < 8; col++) {
			board[0][col].setPiece(whitePieces[col]);
			board[7][col].setPiece(blackPieces[col]);
		}
	}
	
	private void printBoard() {
		System.out.println("  -------------------");
		for (int row = 7; row >= 0; row--) {
			System.out.print((row + 1) + " | ");
			for (int col = 0; col < 8; col++) {
				Square square = board[row][col];
				Piece piece = square.getPiece();
				if (piece != null) {
					String symbol = "";
					switch (piece.getName()) {
						case "PAWN":   symbol = "P"; break;
						case "ROOK":   symbol = "R"; break;
						case "KNIGHT": symbol = "N"; break;
						case "BISHOP": symbol = "B"; break;
						case "QUEEN":  symbol = "Q"; break;
						case "KING":   symbol = "K"; break;
					}
					if (piece.getColor() == Color.BLACK) {
						symbol = symbol.toLowerCase();
					}
					System.out.print(symbol + " ");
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

	// Fonction de debug pour tester les déplacements d'une case (ex: "A2", "B1")
	public void debugDeplacements() {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Entrez une case (ex: A1) : ");
		String input = scanner.nextLine().trim().toUpperCase();

		// Vérification du format (2 caractères : lettre A-H et chiffre 1-8)
		if (input.length() != 2 || input.charAt(0) < 'A' || input.charAt(0) > 'H'
				|| input.charAt(1) < '1' || input.charAt(1) > '8') {
			System.out.println("Format invalide ! Utilisez une lettre (A-H) suivie d'un chiffre (1-8).");
			return;
		}

		// Conversion en indices du tableau (0..7)
		int col = input.charAt(0) - 'A';
		int row = input.charAt(1) - '1';

		Square selectedSquare = getSquare(row, col);
		Piece piece = selectedSquare.getPiece();

		if (piece == null) {
			System.out.println("Aucune pièce sur la case " + input + ".");
			return;
		}

		System.out.println("Pièce trouvée : " + piece.getColor() + " " + piece.getName() + " en " + input);

		Square[] coupsPossibles = piece.getDeplacement(selectedSquare, this);

		if (coupsPossibles == null || coupsPossibles.length == 0) {
			System.out.println("Aucun déplacement possible pour cette pièce.");
		} else {
			System.out.print("Déplacements possibles : ");
			for (int i = 0; i < coupsPossibles.length; i++) {
				Square dest = coupsPossibles[i];
				char destCol = (char) ('A' + dest.getCol());
				int destRow = dest.getRow() + 1;
				System.out.print("" + destCol + destRow);
				if (i < coupsPossibles.length - 1) {
					System.out.print(", ");
				}
			}
			System.out.println();
		}
	}
}