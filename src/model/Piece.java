package model;

public class Piece {
    private String name;
    private Color color;

    private Piece(String n, Color c) {
        this.name = n;
        this.color = c;
    }

    public static final Piece BLACKPAWN = new Piece("PAWN",Color.BLACK);
    public static final Piece WHITEPAWN = new Piece("PAWN",Color.WHITE);
    public static final Piece BLACKROOK = new Piece("ROOK",Color.BLACK);
    public static final Piece WHITEROOK = new Piece("ROOK",Color.WHITE);
    public static final Piece BLACKKNIGHT = new Piece("KNIGHT",Color.BLACK);
    public static final Piece WHITEKNIGHT = new Piece("KNIGHT",Color.WHITE);
    public static final Piece BLACKBISHOP = new Piece("BISHOP",Color.BLACK);
    public static final Piece WHITEBISHOP = new Piece("BISHOP",Color.WHITE);
    public static final Piece BLACKQUEEN = new Piece("QUEEN",Color.BLACK);
    public static final Piece WHITEQUEEN = new Piece("QUEEN",Color.WHITE);
    public static final Piece BLACKKING = new Piece("KING",Color.BLACK);
    public static final Piece WHITEKING = new Piece("KING",Color.WHITE);

    public String getName() {
        return name;
    }

    public Color getColor() {
        return color;
    }
}