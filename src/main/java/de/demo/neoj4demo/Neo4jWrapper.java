package de.demo.neoj4demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.neo4j.core.Neo4jClient;
import org.springframework.data.neo4j.core.Neo4jOperations;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Map;

@Service
public class Neo4jWrapper {

	private final Neo4jClient neo4jClient;


	@Autowired
	private final Neo4jOperations neo4jOperations;


	@Autowired
	public Neo4jWrapper(Neo4jClient neo4jClient,Neo4jOperations neo4jOperations) {
		this.neo4jClient = neo4jClient;
		this.neo4jOperations = neo4jOperations;
	}

	public Collection<Map<String, Object>> getAllNodes(){

		return neo4jClient.query("MATCH (n) RETURN n")
			.fetch()
			.all();
	}
	public Collection<Map<String, Object>> getNodesWithEdges(){
		return neo4jClient.query("MATCH (a)-[r]->(b) RETURN a,r,b")
			.fetch()
			.all();
	}

	public Collection<Map<String, Object>> getNodesWithEdgesInAllDirections(){
		return neo4jClient.query("MATCH (a)-[r]-(b) RETURN a,r,b")
			.fetch()
			.all();
	}

	public Collection<Map<String, Object>> getNodesWithOwnedByProperty(){

		return neo4jClient.query("MATCH (a)-[r]-(b) RETURN a,r,b")
			.fetch()
			.all();
	}
}
