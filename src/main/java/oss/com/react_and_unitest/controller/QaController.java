package oss.com.react_and_unitest.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import oss.com.react_and_unitest.payload.test.TestDto;
import oss.com.react_and_unitest.service.TestQueryService;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/tests")
@RequiredArgsConstructor
public class QaController {

    private final TestQueryService testQueryService;

    @GetMapping("/{id}/tree")
    public Mono<TestDto> getTree(@PathVariable("id") Long id) {
        return testQueryService.getTestTree(id)
                .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND, "Test topilmadi")));
    }
}