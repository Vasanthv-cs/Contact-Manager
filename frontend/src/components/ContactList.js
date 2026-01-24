import React, { useEffect, useState } from "react";
import ContactService from "../services/ContactService";
import { Link } from "react-router-dom";

export default function ContactList() {
  const [contacts, setContacts] = useState([]);

  useEffect(() => {
    loadContacts();
  }, []);

  const loadContacts = async () => {
    const result = await ContactService.getAllContacts();
    setContacts(result.data);
  };

  const deleteContact = async (id) => {
    await ContactService.deleteContact(id);
    loadContacts(); // refresh list
  };

  return (
    <div className="container mt-4">
      <h2 className="text-center mb-4">Contact List</h2>
      <table className="table table-bordered table-striped">
        <thead>
          <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Phone</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          {contacts.map((contact) => (
            <tr key={contact.id}>
              <td>{contact.id}</td>
              <td>{contact.name}</td>
              <td>{contact.email}</td>
              <td>{contact.phone}</td>
              <td>
                <Link to={`/edit/${contact.id}`} className="btn btn-warning btn-sm me-2">Edit</Link>
                <button onClick={() => deleteContact(contact.id)} className="btn btn-danger btn-sm">Delete</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
