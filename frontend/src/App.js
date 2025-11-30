import React, {useState,useEffect} from 'react';
import axios from 'axios';

function App(){
  const [token,setToken]=useState('');
  const [email,setEmail]=useState('');
  const [password,setPassword]=useState('');
  const [leaves,setLeaves]=useState([]);
  const [userId,setUserId]=useState(1);

  const login = async ()=>{
    try{
      const res = await axios.post('/api/auth/login',{email,password});
      setToken(res.data);
      alert('Logged in — token received');
    }catch(e){ alert('Login failed'); }
  };

  const apply = async ()=>{
    try{
      const body = {userId, leaveType: 'SICK', fromDate: '2025-01-01', toDate: '2025-01-02', reason: 'Test'};
      await axios.post('/api/leaves/apply', body);
      alert('Applied');
    }catch(e){alert('Apply failed');}
  };

  const getAll = async ()=>{
    try{
      const res = await axios.get('/api/leaves/all');
      setLeaves(res.data);
    }catch(e){console.error(e);}
  };

  return <div style={{padding:20}}>
    <h2>Staff Leave System (Demo)</h2>
    <div>
      <input placeholder="email" value={email} onChange={e=>setEmail(e.target.value)}/>
      <input placeholder="password" value={password} onChange={e=>setPassword(e.target.value)}/>
      <button onClick={login}>Login</button>
    </div>
    <div style={{marginTop:10}}>
      <input type="number" value={userId} onChange={e=>setUserId(e.target.value)}/>
      <button onClick={apply}>Apply Leave</button>
      <button onClick={getAll}>Get All Leaves</button>
    </div>
    <div style={{marginTop:20}}>
      <h3>Leaves</h3>
      <pre>{JSON.stringify(leaves, null, 2)}</pre>
    </div>
  </div>
}

export default App;
