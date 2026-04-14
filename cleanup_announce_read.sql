-- 清理已删除公告的已读记录
DELETE FROM announce_read WHERE announce_id NOT IN (SELECT announce_id FROM announcement);
