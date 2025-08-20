-- ===============================
-- Recruitment Data Tables
-- ===============================

CREATE TABLE candidates (
                            candidate_id SERIAL PRIMARY KEY,
                            full_name VARCHAR(255) NOT NULL,
                            email VARCHAR(255) UNIQUE,
                            phone VARCHAR(50),
                            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE candidate_cvs (
                               cv_id SERIAL PRIMARY KEY,
                               candidate_id INT REFERENCES candidates(candidate_id) ON DELETE CASCADE,
                               file_name VARCHAR(255),
                               file_path TEXT,           -- Path to stored file if originals are kept
                               cv_text TEXT,             -- Extracted raw text from the CV
                               uploaded_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE skills (
                        skill_id SERIAL PRIMARY KEY,
                        skill_name VARCHAR(100) UNIQUE NOT NULL
);

CREATE TABLE candidate_skills (
                                  cv_id INT REFERENCES candidate_cvs(cv_id) ON DELETE CASCADE,
                                  skill_id INT REFERENCES skills(skill_id),
                                  experience_years NUMERIC(4,2),
                                  score NUMERIC(5,2),
                                  PRIMARY KEY (cv_id, skill_id)
);