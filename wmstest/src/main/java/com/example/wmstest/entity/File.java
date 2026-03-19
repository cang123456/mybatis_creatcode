package com.example.wmstest.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 文件存储表
 * </p>
 *
 * @author buyaola
 * @since 2026-03-13
 */
@Getter
@Setter
@ToString
@TableName("file")

public class File implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 文件存储名称（UUID+后缀）
     */
    @TableField("file_name")
    private String fileName;

    /**
     * 文件原始名称
     */
    @TableField("original_name")
    private String originalName;

    /**
     * 文件存储路径（绝对路径）
     */
    @TableField("file_path")
    private String filePath;

    /**
     * 文件大小（字节）
     */
    @TableField("file_size")
    private Long fileSize;

    /**
     * 文件类型（如jpg、pdf、txt）
     */
    @TableField("file_type")
    private String fileType;

    /**
     * 文件MIME类型（如image/jpeg）
     */
    @TableField("content_type")
    private String contentType;

    /**
     * 上传时间
     */
    @TableField("upload_time")
    private LocalDateTime uploadTime;

    /**
     * 上传人（可选）
     */
    @TableField("upload_user")
    private String uploadUser;

    /**
     * 是否删除（0-未删，1-已删）
     */
    @TableField("is_delete")
    private Boolean isDelete;

    /**
     * 备注信息
     */
    @TableField("remark")
    private String remark;
}
