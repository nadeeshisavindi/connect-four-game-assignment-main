package lk.ijse.dep.service;

public class BoardImpl implements Board {
    private final Piece[][] pieces;
    private final BoardUI boardUI;

    public BoardImpl(BoardUI boardUI){
        this.boardUI = boardUI;
        this.pieces = new Piece[NUM_OF_COLS][NUM_OF_ROWS];
        for(int c = 0; c<NUM_OF_COLS; c++){
            for(int r = 0; r<NUM_OF_ROWS; r++){
                pieces[c][r] = Piece.EMPTY;
            }
        }
    }

    @Override
    public BoardUI getBoardUI(){
        return boardUI;
    }

    @Override
    public int findNextAvailableSpot(int col){
        for(int i=0; i<NUM_OF_ROWS; i++){
            if(pieces[col][i] == Piece.EMPTY){
                return i;
            }
        }
        return -1;
    }
    @Override
    public boolean isLegalMove(int col){
        return findNextAvailableSpot(col) != -1;
    }
    @Override
    public boolean existLegalMoves() {
        for(int col=0;col<NUM_OF_COLS;col++){
            if(isLegalMove(col)){
                return true;
            }
        }
        return false;
    }

    @Override
    public void updateMove(int col,Piece move) {
        int row = findNextAvailableSpot(col);
        pieces[col][row] = move;
    }
    @Override
    public void updateMove(int col,int row,Piece move) {
        pieces[col][row] = move;
    }

    @Override
    public Winner findWinner() {
        Piece[][] p = pieces;

        // Horizontal
        for (int row = 0; row < NUM_OF_ROWS; row++) {
            for (int col = 0; col <= NUM_OF_COLS - 4; col++) {   // stop 3 early
                Piece piece = p[col][row];
                if (piece != Piece.EMPTY &&
                        piece == p[col + 1][row] &&
                        piece == p[col + 2][row] &&
                        piece == p[col + 3][row]) {
                    return new Winner(piece, col, row, col + 3, row);
                }
            }
        }

        // Vertical
        for (int col = 0; col < NUM_OF_COLS-3; col++) {
            for (int row = 0; row <= NUM_OF_ROWS-4 ; row++) {   //  use +1,+2,+3
                Piece piece = p[col][row];
                if (piece != Piece.EMPTY &&
                        piece == p[col][row + 1] &&
                        piece == p[col][row + 2] &&
                        piece == p[col][row + 3]) {
                    return new Winner(piece, col, row, col, row + 3);
                }
            }
        }

        // Diagonal (\)
        for (int col = 0; col <= NUM_OF_COLS -3; col++) {
            for (int row = 0; row <= NUM_OF_ROWS-4; row++) {
                Piece piece = p[col][row];
                if (piece != Piece.EMPTY &&
                        piece == p[col + 1][row + 1] &&
                        piece == p[col + 2][row + 2] &&
                        piece == p[col + 3][row + 3]) {
                    return new Winner(piece, col, row, col + 3, row + 3);
                }
            }
        }

        // Diagonal (/)
        for (int col = 0; col <= NUM_OF_COLS ; col++) {
            for (int row = 3; row < NUM_OF_ROWS; row++) {
                Piece piece = p[col][row];
                if (piece != Piece.EMPTY &&
                        piece == p[col + 1][row - 1] &&
                        piece == p[col + 2][row - 2] &&
                        piece == p[col + 3][row - 3]) {
                    return new Winner(piece, col, row, col + 3, row - 3);
                }
            }
        }

        return new Winner(Piece.EMPTY);
    }

    //edit
    @Override
    public Board cloneBoard() {
        BoardImpl clone = new BoardImpl(this.boardUI);
        for (int c = 0; c < NUM_OF_COLS; c++) {
            for (int r = 0; r < NUM_OF_ROWS; r++) {
                clone.pieces[c][r] = this.pieces[c][r];
            }
        }
        return clone;
    }

}
