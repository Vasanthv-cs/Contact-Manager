import React, { useEffect, useState } from "react";
import ContactService from "../services/ContactService";
import { useNavigate, useParams } from "react-router-dom";

export default function EditContact() {
  const [contact, setContact] = useState({ name: "", email: "", phone: "" });
  const navigate = useNavigate();
  const { id } = useParams();

  useEffect(() => {
    loadContact();
  }, []);

  const loadContact = async () => {
    const result = await ContactService.getContactById(id);
    setContact(result.data);
  };

  const handleChange = (e) => {
    setContact({ ...contact, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    await ContactService.updateContact(id, contact);
    navigate("/"); // redirect to contact list
  };

  return (
    <div className="container mt-4">
      <h2 className="text-center mb-4">Edit Contact</h2>
      <form onSubmit={handleSubmit}>
        <div className="mb-3">
          <label>Name</label>
          <input type="text" name="name" className="form-control" value={contact.name} onChange={handleChange} required />
        </div>
        <div className="mb-3">
          <label>Email</label>
          <input type="email" name="email" className="form-control" value={contact.email} onChange={handleChange} required />
        </div>
        <div className="mb-3">
          <label>Phone</label>
          <input type="text" name="phone" className="form-control" value={contact.phone} onChange={handleChange} required />
        </div>
        <button className="btn btn-primary">Update Contact</button>
      </form>
    </div>
  );
}
