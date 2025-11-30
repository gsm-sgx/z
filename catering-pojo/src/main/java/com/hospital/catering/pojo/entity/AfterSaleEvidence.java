package com.hospital.catering.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("after_sale_evidence")
public class AfterSaleEvidence {
    @TableId(type = IdType.AUTO)
    private Long id; // 凭证ID

    @TableField("request_id")
    private Long requestId; // 售后申请ID（外键，关联after_sale_request.id，级联删除）

    @TableField("file_url")
    private String fileUrl; // 文件访问URL（如OSS地址）

    @TableField("file_type")
    private String fileType; // 文件类型：image/jpeg, image/png, video/mp4 等

    @TableField(value = "upload_time", fill = FieldFill.INSERT)
    private LocalDateTime uploadTime; // 上传时间
}