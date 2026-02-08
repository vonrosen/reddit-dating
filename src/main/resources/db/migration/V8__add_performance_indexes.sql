-- Add index on matches.user1 for user-based lookups
CREATE INDEX idx_matches_user1 ON `matches`(user1);

-- Add index on matches.user2 for user-based lookups
CREATE INDEX idx_matches_user2 ON `matches`(user2);

-- Add index on post.deleted_at for filtering active posts
CREATE INDEX idx_post_deleted_at ON `post`(deleted_at);
