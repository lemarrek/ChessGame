package model;

import java.util.ArrayList;
import java.util.List;

public class Piece {
    private String name;
    private Color color;

    private Piece(String n, Color c) {
        this.name = n;
        this.color = c;
    }

    public static final Piece BLACKPAWN = new Piece("PAWN", Color.BLACK);
    public static final Piece WHITEPAWN = new Piece("PAWN", Color.WHITE);
    public static final Piece BLACKROOK = new Piece("ROOK", Color.BLACK);
    public static final Piece WHITEROOK = new Piece("ROOK", Color.WHITE);
    public static final Piece BLACKKNIGHT = new Piece("KNIGHT", Color.BLACK);
    public static final Piece WHITEKNIGHT = new Piece("KNIGHT", Color.WHITE);
    public static final Piece BLACKBISHOP = new Piece("BISHOP", Color.BLACK);
    public static final Piece WHITEBISHOP = new Piece("BISHOP", Color.WHITE);
    public static final Piece BLACKQUEEN = new Piece("QUEEN", Color.BLACK);
    public static final Piece WHITEQUEEN = new Piece("QUEEN", Color.WHITE);
    public static final Piece BLACKKING = new Piece("KING", Color.BLACK);
    public static final Piece WHITEKING = new Piece("KING", Color.WHITE);

    public String getName() {
        return name;
    }

    public Color getColor() {
        return color;
    }

    public Square[] getDeplacement(Square square, Board board) {
        int row = square.getRow();
        int col = square.getCol();
        Piece piece = square.getPiece();
        List<Square> deplacements = new ArrayList<>();

        if (piece == null) {
            return null;
        }

        switch (this.name) {
            case "PAWN":
                if (piece.getColor() == Color.WHITE) {
                    // Déplacements pion blanc (monte vers row + 1)
                    if (row < 7 && board.getSquare(row + 1, col).getPiece() == null) {
                        deplacements.add(board.getSquare(row + 1, col));
                        if (row == 1 && board.getSquare(row + 2, col).getPiece() == null) {
                            deplacements.add(board.getSquare(row + 2, col));
                        }
                    }
                    if (col < 7 && row < 7 &&
                        board.getSquare(row + 1, col + 1).getPiece() != null &&
                        board.getSquare(row + 1, col + 1).getPiece().getColor() == Color.BLACK) {
                        deplacements.add(board.getSquare(row + 1, col + 1));
                    }
                    if (col > 0 && row < 7 &&
                        board.getSquare(row + 1, col - 1).getPiece() != null &&
                        board.getSquare(row + 1, col - 1).getPiece().getColor() == Color.BLACK) {
                        deplacements.add(board.getSquare(row + 1, col - 1));
                    }
                } else {
                    // Déplacements pion noir (descend vers row - 1)
                    if (row > 0 && board.getSquare(row - 1, col).getPiece() == null) {
                        deplacements.add(board.getSquare(row - 1, col));
                        if (row == 6 && board.getSquare(row - 2, col).getPiece() == null) {
                            deplacements.add(board.getSquare(row - 2, col));
                        }
                    }
                    if (col < 7 && row > 0 &&
                        board.getSquare(row - 1, col + 1).getPiece() != null &&
                        board.getSquare(row - 1, col + 1).getPiece().getColor() == Color.WHITE) {
                        deplacements.add(board.getSquare(row - 1, col + 1));
                    }
                    if (col > 0 && row > 0 &&
                        board.getSquare(row - 1, col - 1).getPiece() != null &&
                        board.getSquare(row - 1, col - 1).getPiece().getColor() == Color.WHITE) {
                        deplacements.add(board.getSquare(row - 1, col - 1));
                    }
                }
                break;

            case "ROOK":
                // Haut
                for (int r = row + 1; r <= 7; r++) {
                    if (board.getSquare(r, col).getPiece() == null) {
                        deplacements.add(board.getSquare(r, col));
                    } else {
                        if (board.getSquare(r, col).getPiece().getColor() != piece.getColor()) {
                            deplacements.add(board.getSquare(r, col));
                        }
                        break;
                    }
                }
                // Bas
                for (int r = row - 1; r >= 0; r--) {
                    if (board.getSquare(r, col).getPiece() == null) {
                        deplacements.add(board.getSquare(r, col));
                    } else {
                        if (board.getSquare(r, col).getPiece().getColor() != piece.getColor()) {
                            deplacements.add(board.getSquare(r, col));
                        }
                        break;
                    }
                }
                // Droite
                for (int c = col + 1; c <= 7; c++) {
                    if (board.getSquare(row, c).getPiece() == null) {
                        deplacements.add(board.getSquare(row, c));
                    } else {
                        if (board.getSquare(row, c).getPiece().getColor() != piece.getColor()) {
                            deplacements.add(board.getSquare(row, c));
                        }
                        break;
                    }
                }
                // Gauche
                for (int c = col - 1; c >= 0; c--) {
                    if (board.getSquare(row, c).getPiece() == null) {
                        deplacements.add(board.getSquare(row, c));
                    } else {
                        if (board.getSquare(row, c).getPiece().getColor() != piece.getColor()) {
                            deplacements.add(board.getSquare(row, c));
                        }
                        break;
                    }
                }
                break;

            case "KNIGHT":
                int[][] knightMoves = {
                    {2, 1}, {2, -1}, {-2, 1}, {-2, -1},
                    {1, 2}, {1, -2}, {-1, 2}, {-1, -2}
                };
                for (int[] move : knightMoves) {
                    int newRow = row + move[0];
                    int newCol = col + move[1];
                    if (newRow >= 0 && newRow <= 7 && newCol >= 0 && newCol <= 7) {
                        if (board.getSquare(newRow, newCol).getPiece() == null ||
                            board.getSquare(newRow, newCol).getPiece().getColor() != piece.getColor()) {
                            deplacements.add(board.getSquare(newRow, newCol));
                        }
                    }
                }
                break;

            case "BISHOP":
                // Haut-Droite
                for (int r = row + 1, c = col + 1; r <= 7 && c <= 7; r++, c++) {
                    if (board.getSquare(r, c).getPiece() == null) {
                        deplacements.add(board.getSquare(r, c));
                    } else {
                        if (board.getSquare(r, c).getPiece().getColor() != piece.getColor()) {
                            deplacements.add(board.getSquare(r, c));
                        }
                        break;
                    }
                }
                // Haut-Gauche
                for (int r = row + 1, c = col - 1; r <= 7 && c >= 0; r++, c--) {
                    if (board.getSquare(r, c).getPiece() == null) {
                        deplacements.add(board.getSquare(r, c));
                    } else {
                        if (board.getSquare(r, c).getPiece().getColor() != piece.getColor()) {
                            deplacements.add(board.getSquare(r, c));
                        }
                        break;
                    }
                }
                // Bas-Droite
                for (int r = row - 1, c = col + 1; r >= 0 && c <= 7; r--, c++) {
                    if (board.getSquare(r, c).getPiece() == null) {
                        deplacements.add(board.getSquare(r, c));
                    } else {
                        if (board.getSquare(r, c).getPiece().getColor() != piece.getColor()) {
                            deplacements.add(board.getSquare(r, c));
                        }
                        break;
                    }
                }
                // Bas-Gauche
                for (int r = row - 1, c = col - 1; r >= 0 && c >= 0; r--, c--) {
                    if (board.getSquare(r, c).getPiece() == null) {
                        deplacements.add(board.getSquare(r, c));
                    } else {
                        if (board.getSquare(r, c).getPiece().getColor() != piece.getColor()) {
                            deplacements.add(board.getSquare(r, c));
                        }
                        break;
                    }
                }
                break;

            case "QUEEN":
                // Combinaison Tour (lignes/colonnes) + Fou (diagonales)
                int[][] queenDirs = {
                    {1, 0}, {-1, 0}, {0, 1}, {0, -1},
                    {1, 1}, {1, -1}, {-1, 1}, {-1, -1}
                };
                for (int[] dir : queenDirs) {
                    int r = row + dir[0];
                    int c = col + dir[1];
                    while (r >= 0 && r <= 7 && c >= 0 && c <= 7) {
                        if (board.getSquare(r, c).getPiece() == null) {
                            deplacements.add(board.getSquare(r, c));
                        } else {
                            if (board.getSquare(r, c).getPiece().getColor() != piece.getColor()) {
                                deplacements.add(board.getSquare(r, c));
                            }
                            break;
                        }
                        r += dir[0];
                        c += dir[1];
                    }
                }
                break;

            case "KING":
                int[][] kingMoves = {
                    {1, 0}, {-1, 0}, {0, 1}, {0, -1},
                    {1, 1}, {1, -1}, {-1, 1}, {-1, -1}
                };
                for (int[] move : kingMoves) {
                    int newRow = row + move[0];
                    int newCol = col + move[1];
                    if (newRow >= 0 && newRow <= 7 && newCol >= 0 && newCol <= 7) {
                        if (board.getSquare(newRow, newCol).getPiece() == null ||
                            board.getSquare(newRow, newCol).getPiece().getColor() != piece.getColor()) {
                            deplacements.add(board.getSquare(newRow, newCol));
                        }
                    }
                }
                break;
        }

        return deplacements.toArray(new Square[0]);
    }
}