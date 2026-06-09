package com.human.shop.controller;
import com.human.shop.service.BoardService;
import com.human.shop.vo.BoardVO;
import com.human.shop.vo.PageVO;

import lombok.AllArgsConstructor;

import java.io.File;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@Controller
@AllArgsConstructor
public class BoardController {
    // @Autowired // 컨테이너로 부터 주소 주입 받겠다 
    private final BoardService boardService;
    //클라이언트가 글의 목록을 요청할때 
    @GetMapping("/boards")
    public String getMethodName(
        @ModelAttribute PageVO pageVO,Model model) {
        // System.out.println(pageVO.toString());
        // System.out.println(pageVO.getOffset());
        //데이터베이스로 부터 데이터를 가져오는 작업
        // 컨트롤러는 데이터베이스에서 자료를 가져오는 책임이 없다
        //서비스 레이어에게 요청을 해야함
        //데이터베이스로 부터 총 글의 수를 가져온다
        int totalCount = boardService.getCount();
        pageVO.pageInfo(totalCount);
        //System.out.println(pageVO.toString());

        List<BoardVO> boardlist = boardService.getBoardList(pageVO);
        //컨트롤러가 서비스에게 요청하고 서비스는 매퍼layer에 요청 
        // 컨트롤러가 그 데이터를 받았다.
        // 컨트롤러는 클라이언트 요청 매핑 > 서비스단 > 뷰를 지정
        // 즉, boardlist를 뷰에게 넘긴다. 필요한 객체 Model
        model.addAttribute("boards", boardlist);
        model.addAttribute("pageVO", pageVO);   
        return "board/list"; // 클라이언트가 요청자원을 매핑해서 처리
    }
    @PostMapping("/boards")
    public String postMethodName(
        @ModelAttribute BoardVO boardvo,
        @RequestParam("files") MultipartFile[] files
        //MultipartFile는 첨부파일의 메타데이터 정보를 저장하는 객체
    ) {
        // for(MultipartFile f: files){
        //     System.out.println(f.getOriginalFilename());
        //     System.out.println(f.getSize());
        // }
        // System.out.println(boardvo.toString());
        boardService.insertBoard(boardvo,files);
        return "redirect:/boards";
    }
    
    @GetMapping("/boards/write")
    public String boardwrite() {
        //@RequestParam 어노테이션은 클라이언트가 보낸 파라미터를 받는다
        // 여기서는 필요없어서 삭제
        return "board/write"; //뷰이름
    }

    //삭제
    // 만약 클라이언트가 /boards/delete?id=30 이렇게 보냈다면 querystring방식 -> @RequestParam 받음
    @GetMapping("/boards/delete/{id}") //{} -> 파라미터 1개 받는다는 의미, Pathvariable 방식으로 받겠다
    public String deleteBoard(@PathVariable("id") Long id) {
        //아래 처럼 고민하는 이유가 3Layer로 설계했기 때문
        //고민 : 서비스단에 요청해야하는가?
        // 극단적으로 말하면 컨트롤러는 매퍼가 있는지도 몰라도 됩니다.
        // 클라이언트는 글 삭제를 요청 데이터베이스 삭제 역할은 mapper가 가지고 있음
        // 결론 : 서비스 단에 요청해야한다
        boardService.deleteBoard(id);
        return "redirect:/boards"; //다시 리퀘스트 요청, 컨트롤러로 요청, 뷰이름이 아님
        //고급적으로 표현하자면 뷰리졸브, 뷰리졸브는 뷰 이름으로 매핑 + 다시요청하는 기능
        // 1. 리스트로 화면으로 바꾸려고요 틀린답은 아님 임팩트있는 답도 아님
        // 2. 역할을 추가 설명, deleteboard의 역할은  삭제의 역할이고 
        //추후 보여 줄 화면은 boards요청이 담당하고 있어서 redirect로 설정했어요
        // + 뷰리졸브는 redirect를 보고 다시 request를 요청하는 것으로 알고 있어요
    }
    
    @GetMapping("/boards/{id}")
    public String getMethodName(@PathVariable("id") Long id,Model model) {
        //클라이언트가 id를 보내야하는 이유는
        // 서비스가 글 자세히 보기 ... 쿼리문이 select * from board whter deleted=0 ans id=#{id}
        //자세히 보려는 글을 테이블에서 찾아야 하기 때문에 테이블에서
        //유니트한 속성인 id값이 제격이다
        // boardService.detailBoard(id);
        model.addAttribute("board", boardService.detailBoard(id));
        //1. 첨부파일만 별도로 가져와서 뷰에게 넘긴다.
        // model.addAttribute("files","데이터베이스로부터 가져온 리스트")
        //2. 어차피 boardService.detailBoard(id)를 넘기니까
        //  BoardVO에 첨부파일 저장하는 변수 하나 추가해서
        // 서비스단에서 추가해 달라고 하고 컨트롤러는 수정하지 말자
        // 서비스단에 하는 것이 역할을 생각했을 때 더 낫다라고 판단

        return "board/detail";
    }
    @GetMapping("/boards/edit/{id}")
    public String getBoardEdit(@PathVariable("id") Long id,Model model) {
        //클라이언트가 보낸 아이디 값으로 데이터 베이스 튜플 가져와야함 
        model.addAttribute("board", boardService.detailBoard(id));
        return "board/edit";
    }
    @PostMapping("/boards/update")
    public String boardUpdate(@ModelAttribute BoardVO boardvo) {
        //수정한 글에 아이디가 넘어오는지 확인하기 위한 코드
        // System.out.println(boardvo.toString());
        boardService.updateBoard(boardvo);
        return "redirect:/boards";
    }
    
    //이론 추가 : 컨트롤러는 어떻게 응답을 하느냐 View파일로. 우리는 타임리트로 응답을함
    // 그런데 첨부파일은 파일 자체로 응답을 해야한다.
    @ResponseBody
    @GetMapping("/download/{filename}")
    public ResponseEntity<Resource> downLoadFile(@PathVariable("filename") String filename) {
        String uploadDir = "C:\\upload";
        File file = new File(uploadDir, filename);

        if (!file.exists() || !file.isFile()) {
            return ResponseEntity.notFound().build();
        }

        Resource resource = new FileSystemResource(file);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + filename + "\"")
                .body(resource);
                }
}
