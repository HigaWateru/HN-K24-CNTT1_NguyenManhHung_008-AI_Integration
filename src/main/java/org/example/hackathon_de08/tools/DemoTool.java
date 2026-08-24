package org.example.hackathon_de08.tools;

import jdk.jfr.Description;
import lombok.RequiredArgsConstructor;
import org.example.hackathon_de08.model.entity.Cake;
import org.example.hackathon_de08.repository.CakeRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DemoTool {
    private final CakeRepository cakeRepository;

    @Tool
    @Description("Tool này dùng để tìm kiếm sản phẩm cũng như số lượng còn tồn kho trong cửa hàng")
    public List<Cake> findAll() {
        return cakeRepository.findAll();
    }

    @Tool
    @Description("Tool này dùng để tìm kiếm sản phẩm khi người dùng hỏi về thông tin bánh , yêu cầu truyền vào keyword tên bánh")
    public List<Cake> searchCakeByName(String cakeName){
        return cakeRepository.searchCakeByName(cakeName);
    }
}
