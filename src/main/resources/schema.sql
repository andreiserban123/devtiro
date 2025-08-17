DROP TABLE IF EXISTS "books";
DROP TABLE IF EXISTS "authors";

CREATE TABLE "authors"
(
    "id"   SERIAL PRIMARY KEY,
    "name" text,
    "age"  integer
);

CREATE TABLE "books"
(
    "isbn"      text    not null,
    "title"     text    not null,
    "author_id" integer not null,
    CONSTRAINT "books_pkey" PRIMARY KEY ("isbn"),
    CONSTRAINT "books_author_id_fkey" FOREIGN KEY ("author_id") REFERENCES "authors" ("id")
);