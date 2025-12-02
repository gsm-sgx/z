package com.hospital.catering.pojo.vo.common;

import lombok.Data;
import java.util.List;

@Data
public class PageVO<T> {
    private Long total; // 总条数
    private Integer pages; // 总页数
    private Integer pageNum; // 当前页码
    private Integer pageSize; // 每页条数
    private List<T> list; // 分页数据列表

    // 构造方法（接收MyBatis-Plus分页对象）
    public PageVO(com.baomidou.mybatisplus.extension.plugins.pagination.Page<T> page) {
        this.total = page.getTotal();
        this.pageNum = (int) page.getCurrent();
        this.pageSize = (int) page.getSize();
        this.list = page.getRecords();
        this.pages = (int) Math.ceil((double) total / pageSize);
    }
}