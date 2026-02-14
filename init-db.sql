-- ============================================================
-- MiniMart — Database initialization script
-- Runs ONLY on first MySQL startup (when data volume is empty)
-- Each service owns its own database (microservice pattern)
-- ============================================================

CREATE DATABASE IF NOT EXISTS minimart_auth;
CREATE DATABASE IF NOT EXISTS minimart_catalog;
CREATE DATABASE IF NOT EXISTS minimart_inventory;
CREATE DATABASE IF NOT EXISTS minimart_worker;