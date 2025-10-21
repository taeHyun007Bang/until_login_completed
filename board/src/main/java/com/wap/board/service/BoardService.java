package com.wap.board.service;

import com.wap.board.dto.BoardDTO;
import com.wap.board.entity.BoardEntity;
import com.wap.board.repository.BoardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BoardService {
  private final BoardRepository boardRepository;
  public void save(BoardDTO boardDto) {
    BoardEntity boardEntity = BoardEntity.toSaveEntity(boardDto); //BoardDTO → BoardEntity 변환!
    boardRepository.save(boardEntity); //이미 생성되어있는 예약어와 같이 이미생성된 함수 boardRepository.save 를 의미한다.
  }



//쉽게말해 함수의 내용 코드이며 List<BoardDTO> 이 부분은 반환 타입이다 void와 같은 즉 리스트를 반환한다는 뜻이다
  public List<BoardDTO> findAll() { //findall로 가져올땐 대부분이 list 왜? 한두개가 아니라 여러개니깐
    List<BoardEntity> boardEntityList = boardRepository.findAll(); // findall로 긁어온 내용을엔티티 리스트에 저장한다는 말
    List<BoardDTO> boardDTOList = new ArrayList<>(); //그걸 다시 DTO에 다는것 그냥 엔티티를 쓰지않고 항상 DTO 에 넣어주고 그 DTO
    for (BoardEntity boardEntity: boardEntityList){
      boardDTOList.add(BoardDTO.toBoardDTO(boardEntity));
    }
    return boardDTOList;
  }
}
