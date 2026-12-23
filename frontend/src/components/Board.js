import React, { useState } from 'react';
import './Board.css';

const Board = () => {
  const files = ['a', 'b', 'c', 'd', 'e', 'f', 'g', 'h'];
  const ranks = ['1', '2', '3', '4', '5', '6', '7', '8'];

  // Placeholder pieces - full board setup
  const [pieces, setPieces] = useState({
    'a1': '♜', 'b1': '♞', 'c1': '♝', 'd1': '♛', 'e1': '♚', 'f1': '♝', 'g1': '♞', 'h1': '♜',
    'a2': '♟', 'b2': '♟', 'c2': '♟', 'd2': '♟', 'e2': '♟', 'f2': '♟', 'g2': '♟', 'h2': '♟',
    'a7': '♙', 'b7': '♙', 'c7': '♙', 'd7': '♙', 'e7': '♙', 'f7': '♙', 'g7': '♙', 'h7': '♙',
    'a8': '♖', 'b8': '♘', 'c8': '♗', 'd8': '♕', 'e8': '♔', 'f8': '♗', 'g8': '♘', 'h8': '♖',
  });

  const [promotionState, setPromotionState] = useState(null);

  const isLightSquare = (file, rank) => {
    const fileIndex = files.indexOf(file);
    const rankIndex = parseInt(rank) - 1;
    return (fileIndex + rankIndex) % 2 === 0;
  };

  const triggerPromotion = (square, isWhite) => {
    setPromotionState({ square, isWhite });
  };

  const handlePromotionSelect = (pieceType) => {
    console.log(`Pawn promoted to ${pieceType} at ${promotionState.square}`);
    setPromotionState(null);
  };

  const handleSquareClick = (square) => {
    console.log(`Clicked square: ${square}`);
    // For testing: click on e8 to trigger white pawn promotion
    if (square === 'e8') {
      triggerPromotion(square, true);
    }
    // For testing: click on e1 to trigger black pawn promotion
    if (square === 'e1') {
      triggerPromotion(square, false);
    }
  };

  return (
    <div className="board-container">
      {promotionState && (
        <div className="promotion-menu">
          <div className="promotion-options">
            <button className="promotion-piece" onClick={() => handlePromotionSelect('Queen')}>
              {promotionState.isWhite ? '♕' : '♛'}
            </button>
            <button className="promotion-piece" onClick={() => handlePromotionSelect('Rook')}>
              {promotionState.isWhite ? '♖' : '♜'}
            </button>
            <button className="promotion-piece" onClick={() => handlePromotionSelect('Bishop')}>
              {promotionState.isWhite ? '♗' : '♝'}
            </button>
            <button className="promotion-piece" onClick={() => handlePromotionSelect('Knight')}>
              {promotionState.isWhite ? '♘' : '♞'}
            </button>
          </div>
        </div>
      )}
      <div className="board">
        {/* Rank labels on the left */}
        <div className="rank-labels">
          {ranks.slice().reverse().map((rank) => (
            <div key={`rank-${rank}`} className="rank-label">
              {rank}
            </div>
          ))}
        </div>

        {/* Main board */}
        <div className="board-grid">
          {ranks.slice().reverse().map((rank) =>
            files.map((file) => {
              const square = `${file}${rank}`;
              const piece = pieces[square];
              const isLight = isLightSquare(file, rank);

              return (
                <div
                  key={square}
                  className={`square ${isLight ? 'light' : 'dark'}`}
                  onClick={() => handleSquareClick(square)}
                >
                  {piece && <span className="piece">{piece}</span>}
                </div>
              );
            })
          )}
        </div>

        {/* File labels at the bottom */}
        <div className="file-labels">
          {files.map((file) => (
            <div key={`file-${file}`} className="file-label">
              {file}
            </div>
          ))}
        </div>
      </div>
    </div>
  );
};

export default Board;
