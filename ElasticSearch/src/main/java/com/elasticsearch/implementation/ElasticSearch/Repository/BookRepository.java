package com.elasticsearch.implementation.ElasticSearch.Repository;


import java.util.List;

import org.springframework.data.elasticsearch.annotations.Query;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import com.elasticsearch.implementation.ElasticSearch.model.Book;

public interface BookRepository extends ElasticsearchRepository<Book, String> {

	
	List<Book> findByAuthor(String author);
	
	@Query("{\n"
			+ "    \"query\": {\n"
			+ "        \"fuzzy\": {\n"
			+ "            \"title\": {\n"
			+ "                \"value\": \":?0\",\n"
			+ "                \"fuzziness\": \"AUTO\"\n"
			+ "            }\n"
			+ "        }\n"
			+ "    }\n"
			+ "}\n"
			+ "")
	List<Book> findByTitle(String title);
	
}
