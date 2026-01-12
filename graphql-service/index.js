const { ApolloServer } = require('apollo-server');
const fs = require('fs');
const path = require('path');
const resolvers = require('./resolvers/reservationResolver');

// Charger le schema GraphQL
const typeDefs = fs.readFileSync(path.join(__dirname, 'schema/reservation.graphql'), 'utf8');

const server = new ApolloServer({
    typeDefs,
    resolvers,
    playground: true, // Interface interactive pour tester
    introspection: true
});

server.listen({ port: 4000 }).then(({ url }) => {
    console.log(`GraphQL server ready at ${url}`);
});
