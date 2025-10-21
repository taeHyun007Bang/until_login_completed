package com.wap.board.controller;

import org.springframework.ui.Model;
import com.wap.board.dto.BoardDTO;
import com.wap.board.service.BoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/board") // board를 아래코드에서 계속쓰기 때문에 묶어서 사용 유지보수도 탁월함
public class BoardController {
    private final BoardService boardService;

    @GetMapping ("/save")
    public String saveForm(){
      return "save"; // templates패키지의 save.html을 호출한다는 뜻
    }
    //위 겟멤핑이랑 아래 포스트 멤핑은 둘다 괄호안에 해당 주소로써 요청이 올때 행하는건데 (겟멤핑은 보통 사이트를 열어줄때 사용) 겟으로 왔을때는 위에껄 포스트로 왔을때는 아랫걸 실행
    @PostMapping("/save") //method가 post로된걸로 보내져온요청
    public String save(@ModelAttribute BoardDTO boardDTO){ //save함수를 요청하면 BoardService에 있는 save 함수를 호출한다.
      boardService.save(boardDTO);
      return "index"; //다시 메인화면으로
    }
    @GetMapping("/publiclist") //index.html 전체글 보기와 연결 (/뒤에부분은 던지기 한 글들이 모여있는내 맘대로 정하면됨) 데이터 베이서에서 작성된 게시글에 관한 정보들을 불러와 내가 지정한 html return부분에 띄워주는것이다
    public String findAll(Model model){
        List<BoardDTO> boardDTOList = boardService.findAll(); //게시글 전체니깐 list로 받고
        model.addAttribute( "boardList", boardDTOList);
        return "publiclist";
    }

}


