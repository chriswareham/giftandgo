# syntax=docker/dockerfile:1
FROM postgres:latest
COPY scripts/schema.sql /docker-entrypoint-initdb.d/
