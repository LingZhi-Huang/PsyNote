package com.psynote.psynote.mapper;

import com.psynote.psynote.entity.FileEntity;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 文件Mapper
 */
@Mapper
public interface FileMapper {
    
    @Select("SELECT * FROM file WHERE kb_id = #{kbId}")
    List<FileEntity> findByKbId(String kbId);
    
    @Select("SELECT * FROM file WHERE file_id = #{fileId}")
    FileEntity findByFileId(String fileId);
    
    @Insert("INSERT INTO file(file_id, file_name, file_path, file_type, file_size, kb_id, course_id, " +
            "chunk_count, vector_status, upload_time, update_time) " +
            "VALUES(#{fileId}, #{fileName}, #{filePath}, #{fileType}, #{fileSize}, #{kbId}, #{courseId}, " +
            "#{chunkCount}, #{vectorStatus}, NOW(), NOW())")
    int insert(FileEntity fileEntity);
    
    @Update("UPDATE file SET chunk_count=#{chunkCount}, vector_status=#{vectorStatus}, update_time=NOW() " +
            "WHERE file_id=#{fileId}")
    int update(FileEntity fileEntity);
    
    @Delete("DELETE FROM file WHERE file_id = #{fileId}")
    int delete(String fileId);
}
