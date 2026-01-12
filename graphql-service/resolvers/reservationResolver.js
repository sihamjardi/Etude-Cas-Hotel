const { v4: uuidv4 } = require('uuid');

// Stockage temporaire en mémoire pour l'exemple
const clients = [
    { id: 'c1', nom: 'Doe', prenom: 'John', email: 'john.doe@mail.com', telephone: '0612345678' }
];

const chambres = [
    { id: 'ch1', type: 'simple', prix: 100, disponible: true }
];

let reservations = [];

const resolvers = {
    Query: {
        reservations: () => reservations,
        reservation: (_, { id }) => reservations.find(r => r.id === id),
    },
    Mutation: {
        createReservation: (_, { clientId, chambreId, dateDebut, dateFin, preferences }) => {
            const client = clients.find(c => c.id === clientId);
            const chambre = chambres.find(c => c.id === chambreId);

            if (!client || !chambre) throw new Error('Client ou chambre invalide');

            const reservation = {
                id: uuidv4(),
                client,
                chambre,
                dateDebut,
                dateFin,
                preferences
            };
            reservations.push(reservation);
            return reservation;
        },

        updateReservation: (_, { id, dateDebut, dateFin, preferences }) => {
            const reservation = reservations.find(r => r.id === id);
            if (!reservation) throw new Error('Réservation non trouvée');

            if (dateDebut) reservation.dateDebut = dateDebut;
            if (dateFin) reservation.dateFin = dateFin;
            if (preferences) reservation.preferences = preferences;

            return reservation;
        },

        deleteReservation: (_, { id }) => {
            const index = reservations.findIndex(r => r.id === id);
            if (index === -1) return false;
            reservations.splice(index, 1);
            return true;
        }
    }
};

module.exports = resolvers;
