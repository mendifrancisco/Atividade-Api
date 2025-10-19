package serratec.music.exception;

import java.time.LocalDateTime;
import java.util.List;

	public class ErrorResposta {

		public Integer status;
		public String mensagem;
		public LocalDateTime dataHora;
		public List<String> erros;
		
		public ErrorResposta(Integer status, String mensagem, LocalDateTime dataHora, List<String> erros) {
			super();
			this.status = status;
			this.mensagem = mensagem;
			this.dataHora = dataHora;
			this.erros = erros;
		}

		public Integer getStatus() {
			return status;
		}

		public void setStatus(Integer status) {
			this.status = status;
		}

		public String getMensagem() {
			return mensagem;
		}

		public void setMensagem(String mensagem) {
			this.mensagem = mensagem;
		}

		public LocalDateTime getDataHora() {
			return dataHora;
		}

		public void setDataHora(LocalDateTime dataHora) {
			this.dataHora = dataHora;
		}

		public List<String> getErros() {
			return erros;
		}

		public void setErros(List<String> erros) {
			this.erros = erros;
		}
		
		
}