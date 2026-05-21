package ra.edu.ptit_cntt2_it211_session7_ex1.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ra.edu.ptit_cntt2_it211_session7_ex1.aspect.TransactionAspect;
import ra.edu.ptit_cntt2_it211_session7_ex1.service.TransactionService;

@Controller
@RequiredArgsConstructor
@RequestMapping("api/v1/transaction")
public class TransactionController {
    private final TransactionService transactionService;

    @GetMapping
    public ResponseEntity<Boolean> doTransaction(){
        return new ResponseEntity<>(
                transactionService.processPayment("123", 22),
                HttpStatus.OK
        );
    }
}
