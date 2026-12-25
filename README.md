# biblio 📖⋆. 
biblio is a scientific research paper search engine.


# Entity Relationship Diagram ⋆₊˚⊹

<img width="1079" height="758" alt="image" src="https://github.com/user-attachments/assets/1864df8b-ae26-43b8-ae8a-de64238bbd3f" />


# arXiv Metadata Cleaning ⋆₊˚⊹

## Tech Stack ˚⟡˖ ࣪
* **Database:** MySQL / PostgreSQL
* **Scripting:** Python 3 (`json`, `csv`)
* **Tools:** MySQL Workbench / pgAdmin

## Dataset ˚⟡˖ ࣪
* **Source:** arXiv Metadata Dataset (Initially a JSON array)
* **Scale:** ~300k records
* **Key Fields:** `id`, `submitter`, `authors`, `title`, `categories`, `doi`, `report-no`, `abstract`, `versions`, `authors_parsed`

## Data Cleaning Steps˚⟡˖ ࣪
1. **Preprocessing & Format Conversion (Python)**
   * Converted raw nested JSON arrays into tab-delimited (`.tsv`) files to bypass MySQL Workbench import bottlenecks and delimiter conflicts.
   * Standardized `null` values into `\N` for clean bulk ingestion via `LOAD DATA LOCAL INFILE`.
   * Serialized nested JSON fields (`authors_parsed`, `versions`) and stripped stray newline/tab characters.

2. **Staging & Deduplication (SQL)** ˚⟡˖ ࣪
   * Loaded raw records into an isolated staging table (`arxiv_staging`) to preserve source integrity.
   * Identified and removed duplicate records using window functions (`ROW_NUMBER()`) partitioned by `id`, `title`, and `authors`.
   * Resolved `UNIQUE` constraint conflicts (`uq_doi`) on duplicate or empty DOI entries.

3. **Standardization & Null Handling (SQL)** ˚⟡˖ ࣪
   * Replaced literal `\N` strings and empty strings with proper SQL `NULL` values across optional columns (`doi`, `report-no`).
   * Audited and normalized `categories` tags (e.g., separating `cs`, `astro-ph`, `q-alg`) to ensure accurate filtering.

4. **Migration** ˚⟡˖ ࣪
   * Migrated cleaned records from the staging table into the production target schema.


## Key Challenges I Solved ⋆₊˚⊹
* **Bulk Import Performance:** Bypassed slow GUI import wizards by using `LOAD DATA LOCAL INFILE` with custom TSV escaping.
* **Malformed JSON & Delimiters:** Handled embedded quotes, tabs, and newlines inside abstracts and author lists.
* **Duplicate Resolution:** Safely deduplicated overlapping paper versions without losing valid metadata.

## Resources & References ⋆₊˚⊹
* https://www.youtube.com/watch?v=4UltKCnnnTA&t=2928s
* https://en.wikipedia.org/wiki/Entity%E2%80%93relationship_model

