import React, { useState } from "react";
import ContactService from "../services/ContactService";
import { useNavigate } from "react-router-dom";

export default function AddContact() {
  const [contact, setContact] = useState({ name: "", email: "", phone: "" });
  const navigate = useNavigate();

  const handleChange = (e) => {
    setContact({ ...contact, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    // ✅ Add this validation before sending data to backend
    if (contact.phone.length > 10) {
      alert("Phone number cannot exceed 10 digits");
      return; // Stop form submission
    }

    try {
      await ContactService.createContact(contact);
      navigate("/"); // redirect to contact list
    } catch (error) {
      console.error("Error adding contact:", error);
      alert("Failed to add contact. Please check your input.");
    }
  };

  return (
    <div className="container mt-4">
      <h2 className="text-center mb-4">Add New Contact</h2>
      <form onSubmit={handleSubmit}>
        <div className="mb-3">
          <label>Name</label>
          <input
            type="text"
            name="name"
            className="form-control"
            value={contact.name}
            onChange={handleChange}
            required
          />
        </div>
        <div className="mb-3">
          <label>Email</label>
          <input
            type="email"
            name="email"
            className="form-control"
            value={contact.email}
            onChange={handleChange}
            required
          />
        </div>
        <div className="mb-3">
          <label>Phone</label>
          <input
            type="text"
            name="phone"
            className="form-control"
            value={contact.phone}
            onChange={handleChange}
            required
          />
        </div>
        <button className="btn btn-primary">Save Contact</button>
      </form>
    </div>
  );
}
