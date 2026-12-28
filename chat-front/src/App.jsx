
function App() {
  const canal = 9;

  return (
    <>
      <header className="div_cabecario">

        <h1>Chat</h1>
      </header>

      <hr/>

      <main className="div_area_das_mensagens">

        <h3>CANAL {canal}</h3>


        <div className="div_mensagens"></div>
      </main>

      <hr/>

      <form className="area_de_mandar_mensagens" onSubmit={(e) => e.preventDefault()}>

        <input className="input_mensagem" type="text" placeholder="Digite sua mensagem..." onChange={(e) => console.log(e.target.value)}/>
        
        <button className="mandar_mensagem">➡️ </button>
          
      </form>


    </>
  )
}
export default App
